package com.entity.view;

import com.entity.KechengleibieEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;

import java.io.Serializable;
 

/**
 * 课程类别
 * 后端返回视图实体辅助类   
 * 
 */
@TableName("kechengleibie")
public class KechengleibieView  extends KechengleibieEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public KechengleibieView(){
	}
 
 	public KechengleibieView(KechengleibieEntity kechengleibieEntity){
 	try {
			BeanUtils.copyProperties(this, kechengleibieEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}
}
