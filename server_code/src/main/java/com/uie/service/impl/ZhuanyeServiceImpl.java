package com.uie.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.uie.utils.PageUtils;
import com.uie.utils.Query;


import com.uie.dao.ZhuanyeDao;
import com.uie.entity.ZhuanyeEntity;
import com.uie.service.ZhuanyeService;
import com.uie.entity.view.ZhuanyeView;

@Service("zhuanyeService")
public class ZhuanyeServiceImpl extends ServiceImpl<ZhuanyeDao, ZhuanyeEntity> implements ZhuanyeService {



    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ZhuanyeEntity> page = baseMapper.selectPage(new Query<ZhuanyeEntity>(params).getPage(),new QueryWrapper<ZhuanyeEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<ZhuanyeEntity> wrapper) {
        Page<ZhuanyeEntity> page = baseMapper.selectPage(new Query<ZhuanyeEntity>(params).getPage(),wrapper);
        Page<ZhuanyeView> pageVo = (Page<ZhuanyeView>)page.convert(ZhuanyeView::new);
	    return new PageUtils(pageVo);
 	}
    
	@Override
	public List<ZhuanyeView> selectListView(QueryWrapper<ZhuanyeEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ZhuanyeView selectView(QueryWrapper<ZhuanyeEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
