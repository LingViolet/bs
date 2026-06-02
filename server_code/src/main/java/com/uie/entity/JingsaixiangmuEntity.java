package com.uie.entity;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.lang.reflect.InvocationTargetException;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import com.baomidou.mybatisplus.annotation.*;
import org.springframework.format.annotation.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.beanutils.BeanUtils;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableField;


/**
 * 电子竞技赛事项目
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2025-05-06 15:36:11
 */
@TableName("jingsaixiangmu")
public class JingsaixiangmuEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public JingsaixiangmuEntity() {
		
	}
	
	public JingsaixiangmuEntity(T t) {
		try {
			BeanUtils.copyProperties(this, t);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	/**
	 * 主键id
	 */
	@TableId(type = IdType.AUTO)
	private Long id;
	/**
	 * 赛事名称
	 */
					
	private String jingsaimingcheng;
	
	/**
	 * 赛事等级
	 */
					
	private String jingsaidengji;
	
	/**
	 * 项目分类
	 */
					
	private String xiangmufenlei;
	
	/**
	 * 赛事图片
	 */
					
	private String jingsaitupian;
	
	/**
	 * 赛事人数
	 */
					
	private String jingsairenshu;
	
	/**
	 * 赛事规则
	 */
					
	private String jingsaiguize;
	
	/**
	 * 赛事时间
	 */
					
	private String jingsaishijian;
	
	/**
	 * 赛事详情
	 */
					
	private String jingsaixiangqing;
	

	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

	public Date getAddtime() {
		return addtime;
	}
	public void setAddtime(Date addtime) {
		this.addtime = addtime;
	}
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}
	/**
	 * 设置：赛事名称
	 */
	public void setJingsaimingcheng(String jingsaimingcheng) {
		this.jingsaimingcheng = jingsaimingcheng;
	}
	/**
	 * 获取：赛事名称
	 */
	public String getJingsaimingcheng() {
		return jingsaimingcheng;
	}
	/**
	 * 设置：赛事等级
	 */
	public void setJingsaidengji(String jingsaidengji) {
		this.jingsaidengji = jingsaidengji;
	}
	/**
	 * 获取：赛事等级
	 */
	public String getJingsaidengji() {
		return jingsaidengji;
	}
	/**
	 * 设置：项目分类
	 */
	public void setXiangmufenlei(String xiangmufenlei) {
		this.xiangmufenlei = xiangmufenlei;
	}
	/**
	 * 获取：项目分类
	 */
	public String getXiangmufenlei() {
		return xiangmufenlei;
	}
	/**
	 * 设置：赛事图片
	 */
	public void setJingsaitupian(String jingsaitupian) {
		this.jingsaitupian = jingsaitupian;
	}
	/**
	 * 获取：赛事图片
	 */
	public String getJingsaitupian() {
		return jingsaitupian;
	}
	/**
	 * 设置：赛事人数
	 */
	public void setJingsairenshu(String jingsairenshu) {
		this.jingsairenshu = jingsairenshu;
	}
	/**
	 * 获取：赛事人数
	 */
	public String getJingsairenshu() {
		return jingsairenshu;
	}
	/**
	 * 设置：赛事规则
	 */
	public void setJingsaiguize(String jingsaiguize) {
		this.jingsaiguize = jingsaiguize;
	}
	/**
	 * 获取：赛事规则
	 */
	public String getJingsaiguize() {
		return jingsaiguize;
	}
	/**
	 * 设置：赛事时间
	 */
	public void setJingsaishijian(String jingsaishijian) {
		this.jingsaishijian = jingsaishijian;
	}
	/**
	 * 获取：赛事时间
	 */
	public String getJingsaishijian() {
		return jingsaishijian;
	}
	/**
	 * 设置：赛事详情
	 */
	public void setJingsaixiangqing(String jingsaixiangqing) {
		this.jingsaixiangqing = jingsaixiangqing;
	}
	/**
	 * 获取：赛事详情
	 */
	public String getJingsaixiangqing() {
		return jingsaixiangqing;
	}

}
