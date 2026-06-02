package com.uie.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.uie.utils.PageUtils;
import com.uie.utils.Query;


import com.uie.dao.BaomingxiangmuDao;
import com.uie.entity.BaomingxiangmuEntity;
import com.uie.service.BaomingxiangmuService;
import com.uie.entity.view.BaomingxiangmuView;

@Service("baomingxiangmuService")
public class BaomingxiangmuServiceImpl extends ServiceImpl<BaomingxiangmuDao, BaomingxiangmuEntity> implements BaomingxiangmuService {



    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<BaomingxiangmuEntity> page = baseMapper.selectPage(new Query<BaomingxiangmuEntity>(params).getPage(),new QueryWrapper<BaomingxiangmuEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<BaomingxiangmuEntity> wrapper) {
        Page<BaomingxiangmuEntity> page = baseMapper.selectPage(new Query<BaomingxiangmuEntity>(params).getPage(),wrapper);
        Page<BaomingxiangmuView> pageVo = (Page<BaomingxiangmuView>)page.convert(BaomingxiangmuView::new);
	    return new PageUtils(pageVo);
 	}
    
	@Override
	public List<BaomingxiangmuView> selectListView(QueryWrapper<BaomingxiangmuEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public BaomingxiangmuView selectView(QueryWrapper<BaomingxiangmuEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
