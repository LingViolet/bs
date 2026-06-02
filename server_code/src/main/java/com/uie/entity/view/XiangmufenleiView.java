package com.uie.entity.view;

import com.uie.entity.XiangmufenleiEntity;

import com.baomidou.mybatisplus.annotation.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.uie.utils.EncryptUtil;
 

/**
 * 项目分类
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2025-05-06 15:36:11
 */
@TableName("xiangmufenlei")
public class XiangmufenleiView  extends XiangmufenleiEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public XiangmufenleiView(){
	}
 
 	public XiangmufenleiView(XiangmufenleiEntity xiangmufenleiEntity){
 	try {
			BeanUtils.copyProperties(this, xiangmufenleiEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}



}
