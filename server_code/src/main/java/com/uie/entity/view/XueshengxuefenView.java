package com.uie.entity.view;

import com.uie.entity.XueshengxuefenEntity;

import com.baomidou.mybatisplus.annotation.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.uie.utils.EncryptUtil;
 

/**
 * 学生学分
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2025-05-06 15:36:12
 */
@TableName("xueshengxuefen")
public class XueshengxuefenView  extends XueshengxuefenEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public XueshengxuefenView(){
	}
 
 	public XueshengxuefenView(XueshengxuefenEntity xueshengxuefenEntity){
 	try {
			BeanUtils.copyProperties(this, xueshengxuefenEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}



}
