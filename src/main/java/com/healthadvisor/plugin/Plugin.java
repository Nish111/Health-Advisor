package com.healthadvisor.plugin;

import java.util.Map;

/**
 * Plugin interface inspired by Model Context Protocol (MCP).
 * Allows the AI to use tools to fetch data or perform actions.
 */
public interface Plugin {
    /**
     * Unique name of the plugin/tool.
     */
    String getName();

    /**
     * Description of what this plugin does (used by AI to select the tool).
     */
    String getDescription();

    /**
     * Executes the plugin logic.
     * 
     * @param params Key-value pairs of parameters.
     * @return Result of the operation.
     */
    Object execute(Map<String, Object> params);
}
