package org.pavlov.learn.conf;

import org.aeonbits.owner.ConfigCache;

public class ConfigurationManager {
    /**
     * для создания или получения интерфейса Configuration,
     * из которого можно в свою очередь получить все данные из файла config.properties
     */
    public static Configuration config(){
        return ConfigCache.getOrCreate(Configuration.class);
    }
}
