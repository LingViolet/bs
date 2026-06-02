package com.uie.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.uie.utils.PageUtils;
import com.uie.entity.UsersEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.uie.entity.view.UsersView;


/**
 * 管理员
 *
 * @author 
 * @email 
 * @date 2025-05-06 15:36:11
 */
public interface UsersService extends IService<UsersEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<UsersView> selectListView(QueryWrapper<UsersEntity> wrapper);
   	
   	UsersView selectView(@Param("ew") QueryWrapper<UsersEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<UsersEntity> wrapper);
   	

}

