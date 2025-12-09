package FileAction.WriteAction;

import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class htmlFileWriter implements MyFileWriter {
    /**
     * 将内容写入HTML文件
     * @param path 文件路径（不包含.html后缀）
     * @param content 要写入的HTML内容
     */
    @Override
    public void writeFile(String path, String content) {
        // 创建File对象，自动添加.html后缀
        File file =  new File(path+".html");

        // 检查父目录是否存在，不存在则创建
        if(!file.getParentFile().exists()){
            file.getParentFile().mkdirs();
        }

        // 使用BufferedWriter以UTF-8编码写入文件
        try(BufferedWriter writer = new BufferedWriter(new java.io.FileWriter(file, StandardCharsets.UTF_8))){
            writer.write(content);
        }catch (IOException e){
            // 捕获并打印IO异常信息
            System.out.println(e.getMessage());
        }
    }
}
