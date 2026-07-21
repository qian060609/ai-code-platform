package com.example.aicodegen.core.saver;

import cn.hutool.core.util.StrUtil;
import com.example.aicodegen.ai.model.HtmlCodeResult;
import com.example.aicodegen.exception.BusinessException;
import com.example.aicodegen.exception.ErrorCode;
import com.example.aicodegen.model.enums.CodeGenTypeEnum;

/**
 * HTML代码文件保存器
 *
 * @author luo
 */
public class HtmlCodeFileSaverTemplate extends CodeFileSaverTemplate<HtmlCodeResult> {

    @Override
    protected CodeGenTypeEnum getCodeType() {
        return CodeGenTypeEnum.HTML;
    }

    @Override
    protected void saveFiles(HtmlCodeResult result, String baseDirPath) {
        writeToFile(baseDirPath, "index.html", result.getHtmlCode());
    }

    @Override
    protected void validateInput(HtmlCodeResult result) {
        super.validateInput(result);
        // HTML 代码不能为空
        if (StrUtil.isBlank(result.getHtmlCode())) {
            throw new BusinessException(ErrorCode.SYSTEM_ERROR, "HTML 代码不能为空");
        }
    }
}
