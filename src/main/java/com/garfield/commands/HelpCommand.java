package com.garfield.commands;

import picocli.CommandLine.Command;

@Command(
        name = "help",
        description = "Get help with Garfield's tasks."
)
public class HelpCommand implements Runnable {
    private String helpMessage = String.join("\n",
        "可用命令：",
        "  add     - 创建新任务。示例： add --title \"Buy milk\" 或 -t Buy",
        "            可选：--deadline 2025-10-31T23:59, --priority LOW|MEDIUM|HIGH",
        "  list    - 列出当前任务。支持筛选（实现视具体参数而定）。",
        "            可选：--status OPEN|DONE, --priority LOW|MEDIUM|HIGH",
        "  done    - 标记任务为完成，示例： done <task-id> （由命令实现解析）",
        "  remove  - 删除指定任务，示例： remove <task-id>",
        "  timer   - 启动番茄计时器，示例： timer -w 5 -b 3 -c 2 -d \"true\"（单位：秒）",
        "            可选：--countdown \"true|false\" （是否启用倒计时显示）",
        "            计时器输出是异步打印，可能与您在输入命令时交错显示，这是正常的。",
        "  export  - 将任务导出为 JSON 文件，示例： export --file tasks.json",
        "  help    - 显示此帮助信息",
        "  version - 显示程序版本信息",
        "  exit    - 退出应用程序",
        ""
    ) + "\n";

    @Override
    public void run() {
        System.out.println(helpMessage);
    }
}