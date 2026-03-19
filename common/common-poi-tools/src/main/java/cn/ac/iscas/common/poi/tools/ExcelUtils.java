package cn.ac.iscas.common.poi.tools;


import cn.ac.iscas.common.tools.core.date.DateFormatSafeUtils;
import cn.ac.iscas.common.tools.core.reflect.ReflectUtils;
import cn.hutool.core.io.IoUtil;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.apache.commons.lang3.StringUtils;
import org.apache.poi.hssf.usermodel.*;
import org.apache.poi.openxml4j.exceptions.OpenXML4JException;
import org.apache.poi.openxml4j.opc.OPCPackage;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.eventusermodel.XSSFReader;
import org.apache.poi.xssf.eventusermodel.XSSFSheetXMLHandler;
import org.apache.poi.xssf.model.SharedStrings;
import org.apache.poi.xssf.model.StylesTable;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;
import org.apache.poi.xssf.usermodel.XSSFComment;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.XMLReader;

import javax.xml.parsers.ParserConfigurationException;
import java.beans.IntrospectionException;
import java.beans.PropertyDescriptor;
import java.io.*;
import java.lang.invoke.MethodHandle;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;

/**
 * <p>Excel操作工具类<p/>
 *
 * @author zhuquanwen
 * @date 2024/04/23
 */
@SuppressWarnings({"unused", "AlibabaCommentsMustBeJavadocFormat", "AlibabaLowerCamelCaseVariableNaming", "rawtypes", "unchecked"})
public class ExcelUtils {
    private static final String GT = ">";
    private static final String LT = "<";

    private ExcelUtils() {
    }


    /**
     * 未定义的字段
     */
    public static String NO_DEFINE = "no_define";
    public static int DEFAULT_COLOUMN_WIDTH = 17;


    /**
     * Excel写入文件,支持xls和xlsx
     *
     * @param excelResults excel数据
     * @param path         输出路径
     * @throws ExcelHandlerException e
     */
    public static <T> void exportExcel(List<ExcelResult<T>> excelResults, String path, Type type) throws ExcelHandlerException {
        File file = new File(path);
        try (OutputStream out = new FileOutputStream(file)) {
            exportExcel(excelResults, DEFAULT_COLOUMN_WIDTH, out, type);
        } catch (IOException e) {
            throw new ExcelHandlerException("excel导出出错:" + e.getMessage(), e);
        }
    }

    /**
     * Excel写入输出流，支持xls和xlsx
     *
     * @param results  excel数据
     * @param colWidth 列宽
     * @param out      {@link OutputStream} 输出流
     * @throws ExcelHandlerException e
     */
    @SuppressWarnings({"rawtypes"})
    public static <T> void exportExcel(List<ExcelResult<T>> results, int colWidth, OutputStream out, Type type) throws ExcelHandlerException {
        Workbook workbook = null;
        try {
            // 声明一个工作薄
            workbook = switch (type) {
                case XLS -> new HSSFWorkbook();
                case XLSX -> new SXSSFWorkbook();
            };
            Map<ClassField, MethodHandle> cacheMethod = new HashMap<>(16);
            for (ExcelResult<T> excelResult : results) {
                List<T> list = excelResult.getContent();
                if (type == Type.XLS && list != null && !list.isEmpty() && list.size() > 65534) {
                    throw new ExcelHandlerException("Excel超过了允许的大小");
                }
                LinkedHashMap<String, String> headerMap = excelResult.getHeader();
                LinkedHashMap<String, CellStyle> styleMap = excelResult.getCellStyle();
                CellStyle headerStyle = excelResult.getHeaderStyle();
                Sheet sheet = workbook.createSheet(excelResult.getSheetName());
                int minBytes = Math.max(colWidth, DEFAULT_COLOUMN_WIDTH);
                int[] arrColWidth = new int[headerMap.size()];
                // 产生表格标题行,以及设置列宽
                @SuppressWarnings("MismatchedReadAndWriteOfArray") String[] properties = new String[headerMap.size()];
                String[] headers = new String[headerMap.size()];
                int ii = 0;
                for (String fieldName : headerMap.keySet()) {
                    properties[ii] = fieldName;
                    headers[ii] = fieldName;
                    int bytes = fieldName.getBytes().length;
                    arrColWidth[ii] = Math.max(bytes, minBytes);
                    sheet.setColumnWidth(ii, arrColWidth[ii] * 256);
                    ii++;
                }
                Row headerRow = sheet.createRow(0);
                for (int j = 0; j < headers.length; j++) {
                    headerRow.createCell(j).setCellValue(headerMap.get(headers[j]));
                    if (headerStyle != null) {
                        headerRow.getCell(j).setCellStyle(headerStyle);
                    } else {
                        CellStyle cellStyle = workbook.createCellStyle();
                        DataFormat format = workbook.createDataFormat();
                        cellStyle.setDataFormat(format.getFormat("@"));
                        headerRow.getCell(j).setCellStyle(cellStyle);
                        headerRow.getCell(j).setCellType(CellType.STRING);
                    }
                }
                if (list != null && !list.isEmpty()) {
                    for (int m = 0; m < list.size(); m++) {
                        Row dataRow = sheet.createRow(m + 1);
                        T t = list.get(m);
                        for (int j = 0; j < headers.length; j++) {
                            Cell newCell = dataRow.createCell(j);
                            Object cellValue;
                            if (t instanceof Map tMap) {
                                cellValue = tMap.get(headers[j]);
                            } else {
                                MethodHandle getterMethodHandle = getMethodHandle(t.getClass(), headers[j], cacheMethod);
                                cellValue = getterMethodHandle.invoke(t);
                            }
                            cellValue = handleCellValue(cellValue);
                            newCell.setCellValue(cellValue == null ? "" : String.valueOf(cellValue));
                            if (styleMap != null && styleMap.get(headers[j]) != null) {
                                newCell.setCellStyle(styleMap.get(headers[j]));
                            } else {
                                CellStyle cellStyle = workbook.createCellStyle();
                                DataFormat dataFormat = workbook.createDataFormat();
                                cellStyle.setDataFormat(dataFormat.getFormat("@"));
                                newCell.setCellStyle(cellStyle);
                                newCell.setCellType(CellType.STRING);
                            }
                        }
                    }
                }
            }
            workbook.write(out);
            out.flush();
        } catch (ExcelHandlerException e) {
            throw e;
        } catch (Throwable e) {
            throw new ExcelHandlerException(e);
        } finally {
            try {
                workbook.close();
            } catch (IOException e) {
                System.err.println(e.getMessage());
            }
        }
    }


    /**
     * Excel写入文件,支持xls和xlsx
     *
     * @param excelResults excel数据
     * @param colWidth     列宽
     * @param path         输出路径
     * @throws ExcelHandlerException e
     */
    public static <T> void exportExcel(List<ExcelResult<T>> excelResults, int colWidth, String path, Type type) throws ExcelHandlerException {
        File file = new File(path);
        try (OutputStream out = new FileOutputStream(file)) {
            exportExcel(excelResults, colWidth, out, type);
        } catch (IOException e) {
            throw new ExcelHandlerException("excel导出出错:" + e.getMessage(), e);
        }
    }

    /**
     * 读取excel内容，转为ExcelResult结构
     *
     * @param file xls文件
     * @param type excel类型
     * @return java.util.List<cn.ac.iscas.common.tools.office.excel.ExcelUtils.ExcelResult < java.util.Map < java.lang.String, java.lang.Object>>>
     */
    public static List<ExcelResult<Map<String, Object>>> readExcel(File file, Type type) throws ExcelHandlerException {
        try (InputStream is = new FileInputStream(file)) {
            if (type == Type.XLS) {
                return readXls(is);
            } else {
                return readXlsx(is);
            }
        } catch (IOException e) {
            throw new ExcelHandlerException("xls读取出错:" + e.getMessage(), e);
        }
    }

    /**
     * 读取excel内容，转为ExcelResult结构
     *
     * @param is   输入流
     * @param type excel类型
     * @return java.util.List<cn.ac.iscas.common.tools.office.excel.ExcelUtils.ExcelResult < java.util.Map < java.lang.String, java.lang.Object>>>
     */
    public static List<ExcelResult<Map<String, Object>>> readExcel(InputStream is, Type type) throws ExcelHandlerException {
        if (type == Type.XLS) {
            return readXls(is);
        } else {
            return readXlsx(is);
        }
    }

    /**
     * 从输入流中读取excel的header
     *
     * @param is 输入流
     * @return java.util.List<java.lang.String>
     * @throws ExcelHandlerException e
     */
    public static LinkedHashMap<String, List<String>> readExcelHeader(InputStream is, Type type) throws ExcelHandlerException {
        if (type == Type.XLS) {
            return readXlsHeader(is);
        } else {
            return readXlsxHeader(is);
        }
    }

    /**
     * 从文件中读取excel的header
     *
     * @param file 文件
     * @return java.util.List<java.lang.String>
     * @throws ExcelHandlerException e
     */
    public static LinkedHashMap<String, List<String>> readExcelHeader(File file, Type type) throws ExcelHandlerException {
        try (InputStream is = new FileInputStream(file)) {
            if (type == Type.XLS) {
                return readXlsHeader(is);
            } else {
                return readXlsxHeader(is);
            }
        } catch (IOException e) {
            throw new ExcelHandlerException("读取excel表头出错:" + e.getMessage(), e);
        }
    }

    /**
     * 将excel读取到map中<br/>
     * map以sheet名称为key,以List<Map>为值
     *
     * @param inputStream 文件输入流
     * @param resultMap   结果
     * @param type        类型
     * @throws ExcelHandlerException e
     */
    public static void readExcelToListMap(InputStream inputStream, Map<String, List> resultMap, Type type) throws ExcelHandlerException {
        if (type == Type.XLS) {
            readXlsToListMap(inputStream, resultMap);
        } else {
            readXlsxToListMap(inputStream, resultMap);
        }
    }

    /**
     * 将excel读取到map中<br/>
     * map以sheet名称为key,以List<Map>为值
     *
     * @param file      文件
     * @param resultMap 结果
     * @param type      类型
     * @throws ExcelHandlerException e
     */
    public static void readExcelToListMap(File file, Map<String, List> resultMap, Type type) throws ExcelHandlerException {
        try (InputStream is = new FileInputStream(file)) {
            if (type == Type.XLS) {
                readXlsToListMap(is, resultMap);
            } else {
                readXlsxToListMap(is, resultMap);
            }
        } catch (IOException e) {
            throw new ExcelHandlerException("读取excel出错:" + e.getMessage(), e);
        }
    }

    /**
     * Excel流式写入，不须POI依赖，非空Excel模板暂未做处理，建议使用{@link #flowExportXLSXExcel(List, OutputStream, FlowExcelDataProducer)}
     *
     * @param sheetNames            多个sheet页的名字
     * @param os                    导出的流，可以为文件流或其他输出流
     * @param flowExcelDataProducer 生成数据的回调，会一直回调，直至返回为null
     * @param templateExcelFile     模板excel文件，这里必须为空Excel,否则会出问题，  todo 非空Excel模板暂未做处理
     * @throws Exception e
     * @date 2021/06/02
     * 
     */
    @SuppressWarnings({"resource", "RegExpSimplifiable"})
    public static void flowExportXLSXExcel(List<String> sheetNames, OutputStream os,
                                           FlowExcelDataProducer flowExcelDataProducer, File templateExcelFile) throws Throwable {
        //判断sheet页文件的表达式
        String regex = "xl/worksheets/sheet[0-9]+\\.xml";
        //套一层压缩流写出
        try (ZipOutputStream zos = new ZipOutputStream(os)) {
            ZipFile tmpZipFile = new ZipFile(templateExcelFile);
            Enumeration<? extends ZipEntry> entries = tmpZipFile.entries();
            while (entries.hasMoreElements()) {
                //除了sheet页，其他都直接输出到压缩流内
                ZipEntry zipEntry = entries.nextElement();
                String zipEntryName = zipEntry.getName();
                zos.putNextEntry(new ZipEntry(zipEntryName));
                if (Pattern.matches(regex, zipEntryName)) {
                    //获取对应的sheet页名字
                    String no = StringUtils.substringBetween(zipEntryName, "xl/worksheets/sheet", ".xml");
                    String currentSheetName = sheetNames.get(Integer.parseInt(no) - 1);

                    //如果是sheet页数据，调用回调函数不断获取数据，
                    // 并输出至sheet页，直到获取到的数据为空
                    try (
                            InputStream is = tmpZipFile.getInputStream(zipEntry);
                            InputStreamReader isr = new InputStreamReader(is, StandardCharsets.UTF_8);
                            BufferedReader br = new BufferedReader(isr);
                    ) {
                        OutputStreamWriter osw = new OutputStreamWriter(zos, StandardCharsets.UTF_8);
                        List<String> lines = new ArrayList<>();
                        String line;
                        while ((line = br.readLine()) != null) {
                            lines.add(line);
                        }
                        if (lines.size() != 2) {
                            throw new RuntimeException(String.format("sheet页：%s的格式出现错误", zipEntryName));
                        }
                        //第一行为xml的声明
                        osw.write(lines.get(0));
                        osw.write("\n");
                        //第二行为值以及描述，没换行，按应有的行分割
                        String dataStr = lines.get(1);
                        for (String elementStr : dataStr.replace(GT, GT + "\n").split("\n")) {
                            if (elementStr.trim().startsWith("<sheetData")) {
                                int colCount = 100;

                                osw.write("<sheetData>");

                                int[] rowIndex = new int[1];
                                int times = 0;
                                //获取数据，在sheetData下写入，直至拿不到数据。
                                boolean firstWrite = true;

                                while (true) {
                                    ExcelResult excelResult = flowExcelDataProducer.supply(++times, currentSheetName);
                                    if (excelResult == null) {
                                        break;
                                    }
                                    //写入数据
                                    writeData(osw, excelResult, firstWrite, rowIndex);
                                    firstWrite = false;
                                    osw.flush();
                                }
                                osw.write("</sheetData>\n");
                            } else {
                                osw.write(elementStr);
                            }
                        }
                        osw.flush();
                    }
                } else {
                    //如果是非sheet页数据，直接输出到压缩流内
                    try (InputStream is = tmpZipFile.getInputStream(zipEntry)) {
                        //输出
                        IoUtil.copy(is, zos);
                    }
                }
            }
        }
    }

    /**
     * Excel流式写入，使用POI自动生成Excel空模板，写入，需要POI的依赖
     *
     * @param sheetNames            多个sheet页的名字
     * @param os                    导出的流，可以为文件流或其他输出流
     * @param flowExcelDataProducer 生成数据的回调，会一直回调，直至返回为null
     * @throws Exception e
     * @date 2021/06/02
     * 
     */
    @SuppressWarnings("ResultOfMethodCallIgnored")
    public static void flowExportXLSXExcel(List<String> sheetNames, OutputStream os,
                                           FlowExcelDataProducer flowExcelDataProducer) throws Throwable {
        //通过POI生成一个临时excel，这里可以不用POI，使用一个模板的Excel文件也可以
        File tmpFile = new File("tmpExcel");
        if (!tmpFile.exists()) {
            tmpFile.mkdir();
        }
        tmpFile = new File(tmpFile, UUID.randomUUID() + ".xlsx");
        try {
            try (
                    XSSFWorkbook wb = new XSSFWorkbook();
                    OutputStream fos = new FileOutputStream(tmpFile)
            ) {
                //创建sheet页
                sheetNames.forEach(wb::createSheet);
                wb.write(fos);
            }
            flowExportXLSXExcel(sheetNames, os, flowExcelDataProducer, tmpFile);
        } finally {
            //删除临时文件
            Files.delete(tmpFile.toPath());
        }
    }

    /**
     * 将xls读取到map中<br/>
     * map以sheet名称为key,以List<Map>为值
     *
     * @param inputStream 文件输入流
     * @param resultMap   结果
     * @throws ExcelHandlerException e
     */
    private static void readXlsToListMap(InputStream inputStream, Map<String, List> resultMap) throws ExcelHandlerException {
        try (Workbook wb = WorkbookFactory.create(inputStream)) {
            if (wb instanceof HSSFWorkbook hssfWorkbook) {
                doReadXlsToListMap(hssfWorkbook, resultMap);
            } else {
                throw new ExcelHandlerException("excel文件格式错误，必须是xls格式");
            }
        } catch (ExcelHandlerException e) {
            throw e;
        } catch (Exception e) {
            throw new ExcelHandlerException(e);
        }

    }

    /**
     * 将xlsx读取到map中<br/>
     * map以sheet名称为key,以List<Map>为值
     *
     * @param inputStream 文件输入流
     * @param resultMap   结果
     * @throws ExcelHandlerException e
     * @date 2018/7/14
     * 
     */
    private static void readXlsxToListMap(InputStream inputStream, Map<String, List> resultMap) throws ExcelHandlerException {
        try (OPCPackage opcPackage = OPCPackage.open(inputStream)) {
            // 创建XSSFReader
            XSSFReader reader = new XSSFReader(opcPackage);
            // 获取SharedStringTable对象
            SharedStrings sharedStringsSetting = reader.getSharedStringsTable();
            // 获取styleTable对象
            StylesTable stylesTable = reader.getStylesTable();
            // 创建xmlReader对象
//            XMLReader xmlReader = XMLReaderFactory.createXMLReader();
            XMLReader xmlReader = org.apache.poi.util.XMLHelper.newXMLReader();

            SheetReaderHandler sheetReaderHandler = new SheetReaderHandler(resultMap);
            XSSFSheetXMLHandler xmlHandler = new XSSFSheetXMLHandler(stylesTable, sharedStringsSetting,
                    sheetReaderHandler, false);
            xmlReader.setContentHandler(xmlHandler);
            // 得到所有的 sheet
            XSSFReader.SheetIterator sheetIterator = (XSSFReader.SheetIterator) reader.getSheetsData();
            // 只获取第一个sheet
            while (sheetIterator.hasNext()) {
                try (InputStream stream = sheetIterator.next()) {
                    String sheetName = sheetIterator.getSheetName();
                    // 获取sheetName
                    resultMap.put(sheetName, new ArrayList<>());
                    sheetReaderHandler.setSheetName(sheetName);
                    sheetReaderHandler.setHeader(new ArrayList<>());
                    sheetReaderHandler.setIndex(0);
                    InputSource is = new InputSource(stream);
                    xmlReader.parse(is);
                }
            }
        } catch (IOException | OpenXML4JException | SAXException | ParserConfigurationException e) {
            throw new ExcelHandlerException("读取excel出错:" + e.getMessage(), e);
        }
    }

    /**
     * 将一个输入流输入的的xls格式的excel表头读出来
     *
     * @param is 输入流
     * @return java.util.List<java.lang.String>
     * @throws ExcelHandlerException e
     */
    private static LinkedHashMap<String, List<String>> readXlsHeader(InputStream is) throws ExcelHandlerException {
        LinkedHashMap<String, List<String>> headerMap;
        try (Workbook wb = WorkbookFactory.create(is)) {
            if (wb instanceof HSSFWorkbook hssfWorkbook) {
                headerMap = doReadXlsHeader(hssfWorkbook);
            } else {
                throw new ExcelHandlerException("不支持非xls格式的excel解析");
            }
        } catch (ExcelHandlerException e) {
            throw e;
        } catch (Exception e) {
            throw new ExcelHandlerException(e);
        }
        return headerMap;
    }

    /**
     * 将一个输入流输入的的xlsx格式的excel表头读出来
     *
     * @param inputStream 输入流
     * @return java.util.List<java.lang.String>
     * @throws ExcelHandlerException e
     */
    private static LinkedHashMap<String, List<String>> readXlsxHeader(InputStream inputStream) throws ExcelHandlerException {
        try (OPCPackage opcPackage = OPCPackage.open(inputStream)) {
            // 创建XSSFReader
            XSSFReader reader = new XSSFReader(opcPackage);
            // 获取SharedStringTable对象
            SharedStrings sharedStringsSetting = reader.getSharedStringsTable();
            // 获取styleTable对象
            StylesTable stylesTable = reader.getStylesTable();
            // 创建xmlReader对象
//            XMLReader xmlReader = XMLReaderFactory.createXMLReader();
            XMLReader xmlReader = org.apache.poi.util.XMLHelper.newXMLReader();

            LinkedHashMap<String, List<String>> headerMap = new LinkedHashMap<>();
            SheetHeaderReaderHandler sheetReaderHandler = new SheetHeaderReaderHandler(headerMap);
            XSSFSheetXMLHandler xmlHandler = new XSSFSheetXMLHandler(stylesTable, sharedStringsSetting,
                    sheetReaderHandler, false);
            xmlReader.setContentHandler(xmlHandler);
            // 得到所有的 sheet
            XSSFReader.SheetIterator sheetIterator = (XSSFReader.SheetIterator) reader.getSheetsData();
            // 只获取第一个sheet
            while (sheetIterator.hasNext()) {
                try (InputStream stream = sheetIterator.next()) {
                    // 获取sheetName
                    String sheetName = sheetIterator.getSheetName();
                    sheetReaderHandler.setSheetName(sheetName);
                    sheetReaderHandler.setIndex(0);
                    InputSource is = new InputSource(stream);
                    xmlReader.parse(is);
                }
            }
            return headerMap;
        } catch (IOException | OpenXML4JException | SAXException | ParserConfigurationException e) {
            throw new ExcelHandlerException("读取excel出错:" + e.getMessage(), e);
        }
    }

    /**
     * 读取xls内容，转为ExcelResult结构
     *
     * @param inputStream 输入流
     * @return java.util.List<cn.ac.iscas.common.tools.office.excel.ExcelUtils.ExcelResult < java.util.Map < java.lang.String, java.lang.Object>>>
     */
    private static List<ExcelResult<Map<String, Object>>> readXls(InputStream inputStream) throws ExcelHandlerException {
        List<ExcelResult<Map<String, Object>>> excelResults = new ArrayList<>();
        LinkedHashMap<String, List<String>> headerMap = new LinkedHashMap<>();
        try (Workbook wb = WorkbookFactory.create(inputStream)) {
            for (int i = 0; i < wb.getNumberOfSheets(); i++) {
                List<String> headers = new ArrayList<>();
                //读取sheet(页)
                Sheet sheet = wb.getSheetAt(i);
                ExcelResult<Map<String, Object>> excelResult = new ExcelResult<>();
                excelResult.setSheetName(sheet.getSheetName());
                LinkedHashMap<String, String> header = new LinkedHashMap<>();
                List<Map<String, Object>> content = new ArrayList<>();
                int lastRowNum = sheet.getLastRowNum();
                //读取第一行
                if (lastRowNum >= 0) {
                    Row headerRow = sheet.getRow(0);
                    int totalCells = headerRow.getLastCellNum();
                    //读取表头数据
                    for (int c = 0; c < totalCells; c++) {
                        Cell cell = headerRow.getCell(c);
                        Object value = null;
                        if (cell != null) {
                            value = cell.getStringCellValue();
                        }
                        headers.add(value == null ? null : String.valueOf(value));
                    }
                    headers.forEach(h -> header.put(h, h));
                    excelResult.setHeader(header);
                    // 读取数据
                    for (int j = 1; j <= lastRowNum; j++) {
                        Row row = sheet.getRow(j);
                        short lastCellNum = row.getLastCellNum();
                        Map<String, Object> data = new HashMap<>();
                        for (int c = 0; c < lastCellNum; c++) {
                            Cell cell = row.getCell(c);
                            Object value = null;
                            if (cell != null) {
                                value = cell.getStringCellValue();
                            }
                            String key = headers.get(c);
                            data.put(key, value);
                        }
                        content.add(data);
                    }
                    excelResult.setContent(content);
                }
                excelResults.add(excelResult);
            }
        } catch (IOException e) {
            throw new ExcelHandlerException("读取xls出错:" + e.getMessage(), e);
        }
        return excelResults;
    }

    /**
     * 读取xlsx内容，转为ExcelResult结构
     *
     * @param inputStream 输入流
     * @return java.util.List<cn.ac.iscas.common.tools.office.excel.ExcelUtils.ExcelResult < java.util.Map < java.lang.String, java.lang.Object>>>
     * @date 2024/4/23
     */
    private static List<ExcelResult<Map<String, Object>>> readXlsx(InputStream inputStream) throws ExcelHandlerException {
        try (OPCPackage opcPackage = OPCPackage.open(inputStream)) {
            List<ExcelResult<Map<String, Object>>> excelResults = new ArrayList<>();
            // 创建XSSFReader
            XSSFReader reader = new XSSFReader(opcPackage);
            // 获取SharedStringTable对象
            SharedStrings sharedStringsSetting = reader.getSharedStringsTable();
            // 获取styleTable对象
            StylesTable stylesTable = reader.getStylesTable();
            // 创建xmlReader对象
            XMLReader xmlReader = org.apache.poi.util.XMLHelper.newXMLReader();

            LinkedHashMap<String, List<String>> headerMap = new LinkedHashMap<>();
            SheetAllReaderHandler sheetReaderHandler = new SheetAllReaderHandler();
            XSSFSheetXMLHandler xmlHandler = new XSSFSheetXMLHandler(stylesTable, sharedStringsSetting,
                    sheetReaderHandler, false);
            xmlReader.setContentHandler(xmlHandler);
            // 得到所有的 sheet
            XSSFReader.SheetIterator sheetIterator = (XSSFReader.SheetIterator) reader.getSheetsData();
            // 只获取第一个sheet
            while (sheetIterator.hasNext()) {
                try (InputStream stream = sheetIterator.next()) {
                    // 获取sheetName
                    String sheetName = sheetIterator.getSheetName();
                    sheetReaderHandler.setSheetName(sheetName);
                    sheetReaderHandler.setIndex(0);
                    ExcelResult<Map<String, Object>> excelResult = new ExcelResult<>();
                    sheetReaderHandler.setExcelResult(excelResult);
                    sheetReaderHandler.setHeader(new ArrayList<>());
                    InputSource is = new InputSource(stream);
                    xmlReader.parse(is);
                    excelResults.add(excelResult);
                }
            }
            return excelResults;
        } catch (IOException | OpenXML4JException | SAXException | ParserConfigurationException e) {
            throw new ExcelHandlerException("读取xlsx出错:" + e.getMessage(), e);
        }
    }

    private static LinkedHashMap<String, List<String>> doReadXlsHeader(HSSFWorkbook hssfWb) {
        LinkedHashMap<String, List<String>> headerMap = new LinkedHashMap<>();
        for (int i = 0; i < hssfWb.getNumberOfSheets(); i++) {
            List<String> headers = new ArrayList<>();
            //读取sheet(页)
            HSSFSheet xssfSheet = hssfWb.getSheetAt(i);
            //读取第一行
            HSSFRow xssfRow = xssfSheet.getRow(0);
            if (xssfRow != null) {
                int totalCells = xssfRow.getLastCellNum();
                //读取列，从第一列开始
                for (int c = 0; c < totalCells; c++) {
                    HSSFCell cell = xssfRow.getCell(c);
                    if (cell == null) {
                        continue;
                    }
                    Object value = cell.getStringCellValue();
                    headers.add(String.valueOf(value));
                }
            }
            headerMap.put(xssfSheet.getSheetName(), headers);
        }
        return headerMap;
    }

    @Data
    private static class SheetReaderHandler implements XSSFSheetXMLHandler.SheetContentsHandler {
        private Map<String, List> resultMap;
        private Map<String, Object> tmpMap;
        private String sheetName;
        private List<String> header;
        private int index = 0;
        private int j = 0;


        public SheetReaderHandler(Map<String, List> resultMap) {
            this.resultMap = resultMap;
        }

        @Override
        public void startRow(int i) {
            tmpMap = new HashMap<>();
            j = 0;
        }

        @Override
        public void endRow(int i) {
            index++;
            if (i != 0) {
                resultMap.computeIfAbsent(sheetName, k -> new ArrayList<>()).add(tmpMap);
            }
        }

        @Override
        public void cell(String s, String s1, XSSFComment xssfComment) {
            if (index == 0) {
                header.add(s1);
            } else {
                if (header.size() > j) {
                    tmpMap.put(header.get(j++), s1);
                }
            }
        }
    }

    @Data
    private static class SheetHeaderReaderHandler implements XSSFSheetXMLHandler.SheetContentsHandler {
        private int index = 0;
        private LinkedHashMap<String, List<String>> headerMap;
        private String sheetName;

        public SheetHeaderReaderHandler(LinkedHashMap<String, List<String>> headerMap) {
            this.headerMap = headerMap;
        }

        @Override
        public void startRow(int i) {
        }

        @Override
        public void endRow(int i) {
            index++;
        }

        @Override
        public void cell(String s, String s1, XSSFComment xssfComment) {
            if (index == 0) {
                headerMap.computeIfAbsent(sheetName, key -> new ArrayList<>()).add(s1);
            }
        }
    }

    @Data
    private static class SheetAllReaderHandler implements XSSFSheetXMLHandler.SheetContentsHandler {
        private Map<String, Object> tmpMap;
        private String sheetName;
        private List<String> header;
        private int index = 0;
        private int j = 0;
        private ExcelResult<Map<String, Object>> excelResult;

        @Override
        public void startRow(int i) {
            excelResult.setSheetName(sheetName);
            tmpMap = new HashMap<>();
            j = 0;
        }

        @Override
        public void endRow(int i) {
            index++;
            if (i == 0) {
                // 表头
                LinkedHashMap<String, String> headerMap = new LinkedHashMap<>();
                header.forEach(h -> headerMap.put(h, h));
                excelResult.setHeader(headerMap);
            } else {
                if (excelResult.getContent() == null) {
                    List<Map<String, Object>> items = new ArrayList<>();
                    excelResult.setContent(items);
                }
                excelResult.getContent().add(tmpMap);
            }
        }

        @Override
        public void cell(String s, String s1, XSSFComment xssfComment) {
            if (index == 0) {
                header.add(s1);
            } else {
                if (header.size() > j) {
                    tmpMap.put(header.get(j++), s1);
                }
            }
        }
    }

    private static void doReadXlsToListMap(HSSFWorkbook wb, Map<String, List> resultMap) {
        //读取sheet(页)
        for (int numSheet = 0; numSheet < wb.getNumberOfSheets(); numSheet++) {
            List<Map> list = new ArrayList<>();
            HSSFSheet xssfSheet = wb.getSheetAt(numSheet);
            if (xssfSheet == null) {
                continue;
            }
            int totalRows = xssfSheet.getLastRowNum();
            //读取Row,从第二行开始
            for (int rowNum = 1; rowNum <= totalRows; rowNum++) {
                HSSFRow xssfRow = xssfSheet.getRow(rowNum);
                if (xssfRow != null) {
                    Map map = new LinkedHashMap();
                    int totalCells = xssfRow.getLastCellNum();
                    //读取列，从第一列开始
                    for (int c = 0; c < totalCells; c++) {
                        HSSFCell cell = xssfRow.getCell(c);
                        if (cell == null) {
                            continue;
                        }
                        Object value = switch (cell.getCellType()) {
                            case NUMERIC -> cell.getNumericCellValue();
                            case STRING -> cell.getStringCellValue();
                            case BOOLEAN -> cell.getBooleanCellValue();
                            case FORMULA -> cell.getCellFormula();
                            case BLANK -> "";
                            case ERROR -> "非法字符";
                            default -> null;
                        };
                        String key = xssfSheet.getRow(0).getCell(c).getStringCellValue();
                        map.put(key, value);
                    }
                    Set set = map.keySet();
                    boolean addFlag = false;
                    for (Object obj : set) {
                        if (map.get(obj) != null && !"".equals(map.get(obj))) {
                            addFlag = true;
                        }
                    }
                    if (addFlag) {
                        list.add(map);
                    }
                }
            }
            if (resultMap.get(xssfSheet.getSheetName()) != null) {
                List<Map> listx = resultMap.get(xssfSheet.getSheetName());
                listx.addAll(list);
            } else {
                resultMap.put(xssfSheet.getSheetName(), list);
            }
        }

    }

    public static HSSFCellStyle getHSSFCellStyle(HSSFWorkbook workbook) {
        // 单元格样式
        HSSFCellStyle cellStyle = workbook.createCellStyle();
        cellStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        cellStyle.setBorderBottom(BorderStyle.THIN);
        cellStyle.setBorderLeft(BorderStyle.THIN);
        cellStyle.setBorderRight(BorderStyle.THIN);
        cellStyle.setBorderTop(BorderStyle.THIN);
        cellStyle.setAlignment(HorizontalAlignment.CENTER);
        cellStyle.setVerticalAlignment(VerticalAlignment.CENTER);
        HSSFFont cellFont = workbook.createFont();
        cellStyle.setFont(cellFont);
        return cellStyle;
    }

    public static CellStyle getSXSSFCellStyle(SXSSFWorkbook workbook) {
        // 单元格样式
        CellStyle cellStyle = workbook.createCellStyle();
        cellStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        cellStyle.setBorderBottom(BorderStyle.THIN);
        cellStyle.setBorderLeft(BorderStyle.THIN);
        cellStyle.setBorderRight(BorderStyle.THIN);
        cellStyle.setBorderTop(BorderStyle.THIN);
        cellStyle.setAlignment(HorizontalAlignment.CENTER);
        cellStyle.setVerticalAlignment(VerticalAlignment.CENTER);
        Font cellFont = workbook.createFont();
//        cellFont.setBoldweight(HSSFFont.BOLDWEIGHT_NORMAL);
        cellStyle.setFont(cellFont);
        return cellStyle;
    }

    /**
     * 样式
     */
    public static HSSFCellStyle getHSSFHeaderStyle(HSSFWorkbook workbook) {
        // 列头样式
        HSSFCellStyle headerStyle = workbook.createCellStyle();
        headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        headerStyle.setBorderBottom(BorderStyle.THIN);
        headerStyle.setBorderLeft(BorderStyle.THIN);
        headerStyle.setBorderRight(BorderStyle.THIN);
        headerStyle.setBorderTop(BorderStyle.THIN);
        headerStyle.setAlignment(HorizontalAlignment.CENTER);
        headerStyle.setVerticalAlignment(VerticalAlignment.CENTER);
        HSSFFont headerFont = workbook.createFont();
        headerFont.setFontHeightInPoints((short) 12);
//        headerFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
        headerFont.setBold(true);
        headerStyle.setFont(headerFont);
        return headerStyle;
    }

    //样式
    public static CellStyle getSXSSFHeaderStyle(SXSSFWorkbook workbook) {
        // 列头样式
        CellStyle headerStyle = workbook.createCellStyle();
        headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        headerStyle.setBorderBottom(BorderStyle.THIN);
        headerStyle.setBorderLeft(BorderStyle.THIN);
        headerStyle.setBorderRight(BorderStyle.THIN);
        headerStyle.setBorderTop(BorderStyle.THIN);
        headerStyle.setAlignment(HorizontalAlignment.CENTER);
        headerStyle.setVerticalAlignment(VerticalAlignment.CENTER);
        Font headerFont = workbook.createFont();
        headerFont.setFontHeightInPoints((short) 12);
//        headerFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
        headerFont.setBold(true);
        headerStyle.setFont(headerFont);
        return headerStyle;
    }


    @Data
    @AllArgsConstructor
    @EqualsAndHashCode
    private static class ClassField {
        private Class tClass;
        private String field;
    }

    private static void writeData(OutputStreamWriter osw, ExcelResult excelResult, boolean firstWrite, int[] rowIndex) throws Throwable {
        String cellStr = "<c r=\"@wordIndex@@index@\" s=\"1\" t=\"s\" ><v>@data@</v></c>";
        List content = excelResult.getContent();
        final LinkedHashMap<String, String> header = excelResult.getHeader();
        //如果是第一次写入，顺带写入表头
        if (firstWrite) {
            int index = 0;
            osw.write("<row r=\"" + 1 + "\">");
            for (Map.Entry<String, String> entry : header.entrySet()) {
                String headerCh = entry.getValue();
                osw.write(cellStr.replace("@wordIndex@", getColNoByIndex(index++))
                        .replace("@index@", "1").replace("@data@", headerCh == null ? "" : headerCh));
            }
            osw.write("</row>");
            rowIndex[0]++;
        }

        //缓存反射的method
        Map<ClassField, MethodHandle> cachedMethodMap = new HashMap<>(16);

        if (content != null) {
            for (int i = 0; i < content.size(); i++) {
                Object t = content.get(i);
                ++rowIndex[0];
                int index = 0;
                osw.write("<row r=\"" + rowIndex[0] + "\">");
                for (Map.Entry<String, String> entry : header.entrySet()) {
                    Object cellValue;
                    if (t instanceof Map) {
                        cellValue = ((Map) t).get(entry.getKey());
                    } else {
                        MethodHandle getterMethodHandle = getMethodHandle(t.getClass(), entry.getKey(), cachedMethodMap);
                        cellValue = getterMethodHandle.invoke(t);
                        //                        cellValue = getReadMethod(cachedMethodMap, entry.getKey(), t.getClass()).invoke(t);
                    }
                    cellValue = handleCellValue(cellValue);
                    osw.write(cellStr.replace("@wordIndex@", getColNoByIndex(index++))
                            .replace("@index@", String.valueOf(rowIndex[0])).replace("@data@", cellValue == null ? "" : cellValue.toString()));
                }
                osw.write("</row>");
                if (i % 100 == 99) {
                    //100个一批flush
                    osw.flush();
                }
            }
        }
        osw.flush();
    }

    private static MethodHandle getMethodHandle(Class tClass, String field, Map<ClassField, MethodHandle> map)
            throws NoSuchFieldException, IllegalAccessException {
        ClassField classField = new ClassField(tClass, field);
        if (map.containsKey(classField)) {
            return map.get(classField);
        }
        MethodHandle methodHandle = ReflectUtils.getGetterMethodHandle(tClass, field);
        map.put(classField, methodHandle);
        return methodHandle;
    }

    private static Method getReadMethod(Map<String, Method> cachedMethodMap, String key, Class clazz) throws IntrospectionException {
        Method method;
        if (!cachedMethodMap.containsKey(key)) {
            PropertyDescriptor pd = new PropertyDescriptor(key, clazz);
            method = pd.getReadMethod();
            cachedMethodMap.put(key, method);
        } else {
            method = cachedMethodMap.get(key);
        }
        return method;
    }

    /**
     * 下标从0开始，获取对应的Excel列的标号，分别为A B C D ...... 26对应AA，27对应AB，依次类推
     */
    private static String getColNoByIndex(int index) {
        if (index < 26) {
            return String.valueOf((char) (index + (int) 'A'));
        } else {
            //最多支持26 * 26列，足够了，就这样吧。
            return getColNoByIndex((index - 26) / 26) + getColNoByIndex((index - 26) % 26);
        }
    }

    private static Object handleCellValue(Object cellValue) {
        if (cellValue instanceof LocalDateTime localDateTime) {
            // 将LocalDateTime类型格式化为字符串
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            return localDateTime.format(formatter);
        } else if (cellValue instanceof LocalDate localDate) {
            // 将LocalDate类型格式化为字符串
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            return localDate.format(formatter);
        } else if (cellValue instanceof Date date) {
            // 将Date类型格式转化为字符串
            return DateFormatSafeUtils.format(date);
        }
        return cellValue;
    }


    public enum Type {
        /**
         * xls格式
         */
        XLS,
        /**
         * xlsx格式
         */
        XLSX;
    }

    @SuppressWarnings("unused")
    public static class ExcelHandlerException extends Exception {
        public ExcelHandlerException() {
            super();
        }

        public ExcelHandlerException(String message) {
            super(message);
        }

        public ExcelHandlerException(String message, Throwable cause) {
            super(message, cause);
        }

        public ExcelHandlerException(Throwable cause) {
            super(cause);
        }

        protected ExcelHandlerException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
            super(message, cause, enableSuppression, writableStackTrace);
        }
    }

    /**
     * Excel结果类bean
     */
    @Data
    public static class ExcelResult<T> {
        /**
         * sheet名称
         */
        private String sheetName;
        /**
         * 表头键值对 key : en ; value :ch
         */
        private LinkedHashMap<String, String> header;
        /**
         * Excel数据
         */
        private List<T> content;
        /**
         * 列的样式
         */
        private LinkedHashMap<String, CellStyle> cellStyle;
        /**
         * 表头的样式
         */
        private CellStyle headerStyle;

    }

}
