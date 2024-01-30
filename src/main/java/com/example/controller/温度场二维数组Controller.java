package com.example.controller;



import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.domain.ResponseResult;
import com.example.domain.entity.温度场二维数组;
import com.example.service.温度场二维数组Service;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;

/**
 * (温度场二维数组)表控制层
 *
 * @author WANGKANG
 * @since 2024-01-30 10:45:22
 */
@RestController
@RequestMapping("wenduchangerweishuzu")
public class 温度场二维数组Controller {
    @Autowired
    private 温度场二维数组Service 温度场二维数组Service;

    @GetMapping
    public ResponseResult getData() {
        LambdaQueryWrapper<温度场二维数组> wrapper = new LambdaQueryWrapper<温度场二维数组>().orderByDesc(温度场二维数组::getId).last("LIMIT 1");
        BaseMapper<温度场二维数组> baseMapper = 温度场二维数组Service.getBaseMapper();
        温度场二维数组 data = baseMapper.selectOne(wrapper);
        System.out.println(data.get时间());
        System.out.println(data.get流体二次风仓热段());
        return ResponseResult.okResult(data);
    }
}

