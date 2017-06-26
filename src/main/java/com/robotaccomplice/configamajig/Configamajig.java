/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.robotaccomplice.configamajig;

import java.io.File;
import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Unmarshaller;

/**
 * 
 * 
 * @author vermi
 */
public interface Configamajig {

    
    public String getSourceFilename();
    
    public void setSourceFilename( String filename );
    
    public File getSourceFile();
    
    public void setSourceFile( File f );
    
    public File toXmlFile( String fileName ) throws ConfigException;

    /**
     * Will pull the configuration file of the specified class based on a file
     * path specified as system property "config.file"
     * 
     * @param <T>
     * @param T
     * @return
     * @throws com.robotaccomplice.configamajig.ConfigException
     */
    public static <T extends ConfigamajigBase> T fromXmlFile( Class T ) 
            throws ConfigException {
        if( System.getProperty( "config.file" ) == null ) {
            throw new ConfigException( "config.file property not specified!" );
        }
        
        return fromXmlFile( T, System.getProperty( "config.file" ) );
    }
    
    /**
     * 
     * @param <T>
     * @param T
     * @param filename
     * @return 
     * @throws com.robotaccomplice.configamajig.ConfigException 
     */
    public static <T extends ConfigamajigBase> T fromXmlFile( Class T, String filename ) 
            throws ConfigException {
        return fromXmlFile( T, new File( filename ) );
    }

    /**
     *
     * @param <T>
     * @param T
     * @param file
     * @return
     * @throws com.robotaccomplice.configamajig.ConfigException
     */
    public static <T extends ConfigamajigBase> T fromXmlFile( Class T, 
            File file ) throws ConfigException {
        String filename = file.getAbsolutePath();
        
        try {
            if( file.exists() && file.canRead() ) {
                JAXBContext jc = JAXBContext.newInstance( T );
                Unmarshaller u = jc.createUnmarshaller();
                T config = ( T ) u.unmarshal( file );
                config.setSourceFilename( file.getAbsolutePath() );
                config.setSourceFile( file );
                return config;
            } else {
                throw new ConfigException( "Config is null for filename " + filename );
            }
        } catch( JAXBException je ) {
            throw new ConfigException( "Unable to load configuration file: \"" + 
                    filename + "\" - " + je.getMessage(), je );
        }
    }
    
    /**
     * An abstract reference to equals intended to encourage proper, atomic comparison of concrete Configamijig objects
     * 
     * @param o
     * @return 
     */
    @Override
    public abstract boolean equals( Object o );
    
    /**
     * An abstract reference to hash intended to encourage proper, atomic comparison of concrete Configamijig objects
     * 
     * @return 
     */
    @Override
    public abstract int hashCode();
}
