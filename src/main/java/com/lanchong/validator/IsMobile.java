package com.lanchong.validator;

import static java.lang.annotation.ElementType.ANNOTATION_TYPE;
import static java.lang.annotation.ElementType.CONSTRUCTOR;
import static java.lang.annotation.ElementType.FIELD;
import static java.lang.annotation.ElementType.METHOD;
import static java.lang.annotation.ElementType.PARAMETER;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import javax.validation.Constraint;
import javax.validation.Payload;

@Target({ METHOD, FIELD, ANNOTATION_TYPE, CONSTRUCTOR, PARAMETER })  //注解可以用在什么类型上
@Retention(RUNTIME)   //让注解在程序运行期间依然存在，如果是lombok那种生成代码式的注解就不用
@Documented           //生成api文档时显示
@Constraint(validatedBy = {IsMobileValidator.class })    //声明这是校验注解，并指定校验器
public @interface  IsMobile {
    //默认为空
    boolean required() default true;    //控制字段是否必填

    String message() default "手机号码格式错误";     //校验失败时的默认错误消息比如  @IsMobile(message = "请输入正确的11位手机号")
                                                                            //private String phone;
    Class<?>[] groups() default { };      //选择哪些校验器   @IsMobile(groups = {AddGroup.class, UpdateGroup.class})
                                                           //private String phone;
    Class<? extends Payload>[] payload() default { };     //用于指定元数据信息，通常用于传递校验的严重级别等附加信息，加了constraint注解必须有这个参数
}
