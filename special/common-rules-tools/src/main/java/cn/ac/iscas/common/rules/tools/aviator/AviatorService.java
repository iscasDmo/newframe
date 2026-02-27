package cn.ac.iscas.common.rules.tools.aviator;

import com.googlecode.aviator.AviatorEvaluator;
import com.googlecode.aviator.runtime.type.AviatorFunction;

import java.util.Map;

/**
 *
 *  内置函数：
 *
 * sysdate()	返回当前日期对象java.util.Date
 * rand()	返回一个介于0-1的随机数，double类型
 * print([out],obj)	打印对象，如果指定out，向out打印，否则输出到控制台
 * println([out],obj)	与print类似，但是在输出后换行
 * now()	返回System.currentTimeMillis
 * string.contains(s1,s2)	判断s1是否包含s2，返回Boolean
 * string.length(s)	求字符串长度,返回Long
 * string.startsWith(s1,s2)	s1是否以s2开始，返回Boolean
 * string.endsWith(s1,s2)	s1是否以s2结尾,返回Boolean
 * string.substring(s,begin[,end])	截取字符串s，从begin到end，end如果忽略的话，将从begin到结尾，与java.util.String.substring一样。
 * math.abs(d)	求d的绝对值
 * math.sqrt(d)	求d的平方根
 * math.pow(d1,d2)	求d1的d2次方
 * math.log(d)	求d的自然对数
 * math.log10(d)	求d以10为底的对数
 * math.sin(d)	正弦函数
 * math.cos(d)	余弦函数
 * math.tan(d)	正切函数
 * map(seq,fun)	将函数fun作用到集合seq每个元素上，返回新元素组成的集合
 * filter(seq,predicate)	将谓词predicate作用在集合的每个元素上，返回谓词为true的元素组成的集合
 * count(seq)	返回集合大小
 * include(seq,element)	判断element是否在集合seq中，返回boolean值
 * sort(seq)	排序集合，仅对数组和List有效，返回排序后的新集合
 * reduce(seq,fun,init)	fun接收两个参数，第一个是集合元素，第二个是累积的init，本函数用于将fun作用在集合每个元素和初始值上面，返回最终的init值
 * seq.eq(value)	返回一个谓词，用来判断传入的参数是否跟value相等,用于filter函数，如filter(seq,seq.eq(3)) 过滤返回等于3的元素组成的集合
 * seq.neq(value)	与seq.eq类似，返回判断不等于的谓词
 * seq.gt(value)	返回判断大于value的谓词
 * seq.ge(value)	返回判断大于等于value的谓词
 * seq.lt(value)	返回判断小于value的谓词
 * seq.le(value)	返回判断小于等于value的谓词
 * seq.nil()	返回判断是否为nil的谓词
 * seq.exists()	返回判断不为nil的谓词``
 *
 * @version 1.0
 * @author zhuquanwen
 * @date 2024/11/7 17:28
 */

public class AviatorService {

    public Object execute(String expression, Map<String, Object> env) {
        return AviatorEvaluator.execute(expression, env);
    }

    public void addFunction(AviatorFunction function) {
        AviatorEvaluator.addFunction(function);
    }

}
