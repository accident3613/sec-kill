package com.lanchong.validator;

import com.lanchong.utils.ValidatorUtil;
import org.apache.commons.lang3.StringUtils;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;

/**
 * @program: SeckillProject
 * @description: 手机格式校验
 **/
public class IsMobileValidator implements ConstraintValidator<IsMobile, String> {  //<IsMobile, String>- 表示：
                                                                                 // 校验 @IsMobile注解 ，校验的目标类型是 String
    private boolean required = true;

    public void initialize(IsMobile constraintAnnotation) {    //自动调用

        required = constraintAnnotation.required();
    }

    public boolean isValid(String value, ConstraintValidatorContext context) {
        if(required) {
            return ValidatorUtil.isMobile(value);
        }else {
            if(StringUtils.isEmpty(value)) {   //不会抛空异常
                return true;
            }else {
                return ValidatorUtil.isMobile(value);
            }
        }
    }

}
