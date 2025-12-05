package cn.ac.iscas.common.mybatis.table.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName
public class ColumnDefinition {
    @TableId(type = IdType.AUTO)
	private Integer id;
	private String tableIdentity;
	private String field;
	private String	header;
    private Integer seq = 9999;
	private Boolean editable = true;
	private Boolean sortable = false;
	private String type;
    private String selectUrl;
	private Boolean search = false;
	private String searchType;
	private Boolean link = false;
	private Boolean addable = true;
	private Boolean hidden = false;
	private String refTable;
	private String refValueColumn;
    private String refLabelColumn;
	private String options;
	private Boolean required = false;
	private String reg;
	private Integer minLength = -1;
	private Integer maxLength = -1;
	private Boolean distinctCol = false;
}
