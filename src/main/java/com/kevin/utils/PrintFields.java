package com.kevin.utils;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class PrintFields {
	
	public static void printAllFields(Object obj) {
	    if (obj == null) {
	        System.out.println("物件為 null");
	        return;
	    }
	    Class<?> clazz = obj.getClass();
	    System.out.println("=== " + clazz.getSimpleName() + " 屬性值 ===");
	    try {
	    	// 往上找父類別
	        while (clazz != null) {
	            for (Field field : clazz.getDeclaredFields()) {
	                String name = field.getName();
	                Object value = null;

	                try {
	                    // 嘗試呼叫 getter
	                    String getterName = "get" + Character.toUpperCase(name.charAt(0)) + name.substring(1);
	                    Method getter = obj.getClass().getMethod(getterName);
	                    value = getter.invoke(obj);
	                } catch (NoSuchMethodException e) {
	                    // 沒有 getter 就直接取值
	                    field.setAccessible(true);
	                    value = field.get(obj);
	                }

	                System.out.println(name + " = " + value);
	            }
	            clazz = clazz.getSuperclass(); // 繼續往上
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
