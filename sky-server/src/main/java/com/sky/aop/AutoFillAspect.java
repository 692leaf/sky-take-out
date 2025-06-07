package com.sky.aop;

import com.sky.annotation.AutoFill;
import com.sky.constant.AutoFillConstant;
import com.sky.context.BaseContext;
import com.sky.enumeration.OperationTypeMapper;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.Signature;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.time.LocalDateTime;

/**
 * @Author:葛子健
 * @Date: 2025/06/06 9:15
 * @Description:
 */

@Aspect
@Component
public class AutoFillAspect {

    @Before("@annotation(com.sky.annotation.AutoFill)")
    public void before(JoinPoint joinPoint) {

// 获取方法签名对象，用于获取被拦截方法的详细信息（如方法名、参数等）
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();

// 从签名中提取出实际的方法对象 Method，可以用来获取方法上的注解或其他信息
        Method method = signature.getMethod();

// 使用反射获取该方法上标注的 AutoFill 注解，用于判断是否需要自动填充字段
        AutoFill autoFill = method.getAnnotation(AutoFill.class);



// 从注解中获取操作类型（INSERT 或 UPDATE），决定要填充哪些字段
        OperationTypeMapper type = autoFill.value();



// 获取方法调用时传入的参数数组，例如 controller 中接收的实体类参数
        Object[] args = joinPoint.getArgs();

// 假设第一个参数就是要操作的实体对象，取出该对象
        Object entity = args[0];

// 获取当前时间，用于填充创建时间和更新时间字段
        LocalDateTime now = LocalDateTime.now();

// 获取实体类的 Class 对象，以便使用反射操作其方法和属性
        Class clazz = entity.getClass();  // 获取实体类

// 根据操作类型进行不同的字段填充逻辑
        if(type == OperationTypeMapper.INSERT){
            try {
                // 如果是插入操作，调用 setCreateDate 方法设置创建时间
                Method method1 = clazz.getMethod(AutoFillConstant.SET_CREATE_TIME, LocalDateTime.class);
                method1.invoke(entity, now);  // 执行方法，填充创建时间

                // 设置更新时间字段（通常与创建时间相同）
                Method method2 = clazz.getMethod(AutoFillConstant.SET_UPDATE_TIME, LocalDateTime.class);
                method2.invoke(entity, now);  // 执行方法，填充更新时间

                // 获取当前登录用户ID（通过线程局部变量 BaseContext 存储）
                Long userId = BaseContext.getCurrentId();

                // 调用 setCreateUser 方法设置创建人ID
                Method method3 = clazz.getMethod(AutoFillConstant.SET_CREATE_USER, Long.class);
                method3.invoke(entity, userId);  // 执行方法，填充创建人ID

                // 设置更新人字段（通常与创建人相同）
                Method method4 = clazz.getMethod(AutoFillConstant.SET_UPDATE_USER, Long.class);
                method4.invoke(entity, userId);  // 执行方法，填充更新人ID

            } catch (Exception e) {
                // 捕获所有异常并抛出运行时异常，防止程序继续执行导致数据不一致
                throw new RuntimeException(e);
            }
        }else{
            try {
                // 如果是更新操作，仅更新 update_date 字段为当前时间
                Method method2 = clazz.getMethod(AutoFillConstant.SET_UPDATE_TIME, LocalDateTime.class);
                method2.invoke(entity, now);  // 执行方法，更新时间

                // 获取当前登录用户ID
                Long userId = BaseContext.getCurrentId();

                // 设置更新人字段
                Method method4 = clazz.getMethod(AutoFillConstant.SET_UPDATE_USER, Long.class);
                method4.invoke(entity, userId);  // 执行方法，填充更新人ID

            } catch (Exception e) {
                // 同样捕获异常并抛出
                throw new RuntimeException(e);
            }
        }


    }

}
