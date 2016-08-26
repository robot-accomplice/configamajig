/*
 * Copyright 2016 Jonathan Machen <jon.machen@robotaccomplice.com>.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.robotaccomplice.configamajig;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardWatchEventKinds;
import java.nio.file.WatchKey;
import java.nio.file.WatchService;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;

/**
 *
 * @author Jon
 * @param <T>
 */
public class ConfigFileWatcher<T extends ConfigamajigBase> implements Runnable {

    private final static Logger LOG = LogManager.getLogger( ConfigFileWatcher.class );
    
    private final File _f;
    private final ConfigEventHandler _ceh;

    /**
     * 
     * @param f
     * @param ceh
     */
    public ConfigFileWatcher( File f, ConfigEventHandler ceh ) {
        _f = f;
        _ceh = ceh;
    }

    /**
     * 
     * @param config
     * @param ceh 
     */
    public ConfigFileWatcher( T config, ConfigEventHandler ceh ) {
        this( new File( config.getSourceFile() ), ceh );
    }

    /**
     * 
     */
    @Override
    public void run() {

        LOG.fatal( "Watching config file:  for changes.", _f.getPath() );
        try {
            Path p = Paths.get( _f.getPath() );
            WatchService w = p.getFileSystem().newWatchService();
            p.register( w, StandardWatchEventKinds.ENTRY_MODIFY );
            
            while( true ) {
                WatchKey wKey = w.take();
                
                if( wKey != null ) {
                    _ceh.configModified( _f );
                }
            }
        } catch( IOException ex ) {
            LOG.fatal( "Encountered an IOException while trying to monitor the config file: " + 
                    ex.getMessage(), ex );
        } catch( InterruptedException ex ) {
            // ignore
        }
    }
}
