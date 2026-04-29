package com.cn.start.controller;

import com.cn.start.common.APIResponse;
import com.cn.start.common.ResponeCode;
import com.cn.start.entity.Resume;
import com.cn.start.permission.Access;
import com.cn.start.permission.AccessLevel;
import com.cn.start.service.ResumeService;
import com.cn.start.utils.AiSearch;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/resume")
public class ResumeController {

    private final static Logger logger = LoggerFactory.getLogger(ResumeController.class);

    @Autowired
    ResumeService service;

    @Value("${File_VUE.uploadPath}")
    private String uploadPath;

    @Autowired
    private AiSearch aiSearch;

    @RequestMapping(value = "/list", method = RequestMethod.GET)
    public APIResponse list(){
        List<Resume> list =  service.getResumeList();

        return new APIResponse(ResponeCode.SUCCESS, "查询成功", list);
    }

    @Access(level = AccessLevel.ADMIN)
    @RequestMapping(value = "/create", method = RequestMethod.POST)
    @Transactional
    public APIResponse create(Resume resume) throws IOException {
        saveResume(resume);

        service.createResume(resume);
        return new APIResponse(ResponeCode.SUCCESS, "创建成功");
    }

    @Access(level = AccessLevel.ADMIN)
    @RequestMapping(value = "/delete", method = RequestMethod.POST)
    public APIResponse delete(String ids){
        System.out.println("ids===" + ids);
        // 批量删除
        String[] arr = ids.split(",");
        for (String id : arr) {
            service.deleteResume(id);
        }
        return new APIResponse(ResponeCode.SUCCESS, "删除成功");
    }

    @Access(level = AccessLevel.ADMIN)
    @RequestMapping(value = "/update", method = RequestMethod.POST)
    @Transactional
    public APIResponse update(Resume resume) throws IOException {
        saveResume(resume);

        service.updateResume(resume);
        return new APIResponse(ResponeCode.SUCCESS, "更新成功");
    }

    //存储在线简历的图片，同时存储附件简历
    public void saveResume(Resume resume) throws IOException {
        //存储头像
        MultipartFile file = resume.getCoverFile();
        String newFileName = null;
        if(file !=null && !file.isEmpty()) {
            // 存文件
            String oldFileName = file.getOriginalFilename();
            String randomStr = UUID.randomUUID().toString();
            newFileName = randomStr + oldFileName.substring(oldFileName.lastIndexOf("."));
            String filePath = uploadPath + File.separator + "assets"+ File.separator +"resumeZ" + File.separator + newFileName;
            File destFile = new File(filePath);
            if(!destFile.getParentFile().exists()){
                destFile.getParentFile().mkdirs();
            }
            file.transferTo(destFile);
        }
        if(!StringUtils.isEmpty(newFileName)) {
            resume.cover = newFileName;//别忘了改变实体对象的cover名称
        }

        //存储附件
        MultipartFile file2 = resume.getRawFile();
        String newFileName2 = null;
        if(file2 !=null && !file2.isEmpty()) {
            // 存文件
            String oldFileName = file2.getOriginalFilename();
            String randomStr = UUID.randomUUID().toString();
            //这里获取后缀出现了点问题，就是.docx老是显示为".document"，.pdf总是显示为".ation/pdf"，所以手动判断
            String fileExtension = oldFileName.substring(oldFileName.lastIndexOf("."));
            if(fileExtension.equals(".document")){
                newFileName2 = randomStr + ".docx";
            }else if(fileExtension.equals(".ation/pdf")){
                newFileName2 = randomStr + ".pdf";
            }
            String filePath = uploadPath + File.separator + "assets"+ File.separator +"resumeZ" + File.separator + newFileName2;
            File destFile = new File(filePath);
            if(!destFile.getParentFile().exists()){
                destFile.getParentFile().mkdirs();
            }
            file2.transferTo(destFile);
        }
        if(!StringUtils.isEmpty(newFileName2)) {
            resume.raw = newFileName2;//别忘了改变实体对象的raw名称
        }

    }

    @RequestMapping(value = "/detail", method = RequestMethod.GET)
    public APIResponse detail(String userId){
        Resume resume =  service.getDetail(userId);

        return new APIResponse(ResponeCode.SUCCESS, "查询成功", resume);
    }

    //进行ai分析
    @RequestMapping(value = "/aiSearch", method = RequestMethod.POST)
    public APIResponse aiSearch(String thing,String salary,String weekendsOff,String background,String education,String technologyStack){
        Map<String, Object> analysisResult  =  aiSearch.recommendJobPosition(thing,salary,weekendsOff,background,education,technologyStack);

        return new APIResponse(ResponeCode.SUCCESS, "分析成功", analysisResult);
    }
}
