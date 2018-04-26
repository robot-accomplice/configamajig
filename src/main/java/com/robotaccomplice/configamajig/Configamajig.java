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
 * The interface representing the structure of a concrete implementation of a Configamajig object
 * 
 * @author Jonathan Machen {@literal <jon.machen@robotaccomplice.com>}
 */
public interface Configamajig {
    
    public String getSourceFilename();
    
    public void setSourceFilename( String filename );
    
    public File getSourceFile();
    
    public void setSourceFile( File f );
    
    public File toXmlFile( String fileName ) throws ConfigException;

    /**
     * A utility method for pulling version, vendor, and spec title values from the manifest and 
     * returning them as a well formatted string for logging or printing purposes
     * 
     * @param c The class for which you want to return manifest details
     * @return 
     */
    public static String fetchDetailsFromManifest( Class c ) {
        Package objectPackage = c.getPackage();
        
        String name = objectPackage.getSpecificationTitle();
        String vendor = objectPackage.getSpecificationVendor();
        String specVersion = objectPackage.getSpecificationVersion();
        
        StringBuilder sb = new StringBuilder();

        sb.append( "\n=====================================================" );
        sb.append( "\n MANIFEST DETAILS: " );
        sb.append( "\n=====================================================" );
        sb.append( "\n Package name           : " ).append( name );
        sb.append( "\n Package vendor         : " ).append( vendor );
        sb.append( "\n Package version        : " ).append( specVersion );
        sb.append( "\n=====================================================" );
        
        return sb.toString();
    }
    
    /**
     * Will pull the configuration file of the specified class based on a file
     * path specified as system property "config.file"
     * 
     * @param <T> The concrete class implementing the Configamajig interface
     * @param T The concrete class implementing the Configamajig interface
     * @return A new instance of the specified class (T)
     * @throws com.robotaccomplice.configamajig.ConfigException A Configamajig specific exception
     */
    public static <T extends Configamajig> T fromXmlFile( Class<? extends Configamajig> T ) 
            throws ConfigException {
        if( System.getProperty( "config.file" ) == null ) {
            throw new ConfigException( "config.file property not specified!" );
        }
        
        return fromXmlFile( T, System.getProperty( "config.file" ) );
    }
    
    /**
     * Will pull the configuration file of the specified class based on a file
     * path specified as system property "config.file"
     * 
     * @param <T> The concrete class implementing the Configamajig interface
     * @param T The concrete class implementing the Configamajig interface
     * @param filename The name of the existing file which contains a configuration matching the object definition in class T
     * @return A new instance of the specified class (T)
     * @throws com.robotaccomplice.configamajig.ConfigException A Configamajig specific exception
     */
    public static <T extends Configamajig> T fromXmlFile( Class<? extends Configamajig> T, String filename ) 
            throws ConfigException {
        return fromXmlFile( T, new File( filename ) );
    }

    /**
     * Will pull the configuration file of the specified class based on a file
     * path specified as system property "config.file"
     * 
     * @param <T> The concrete class implementing the Configamajig interface
     * @param T The concrete class implementing the Configamajig interface
     * @param file The existing file which contains a configuration matching the object definition in class T
     * @return A new instance of the specified class (T)
     * @throws com.robotaccomplice.configamajig.ConfigException A Configamajig specific exception
     */
    public static <T extends Configamajig> T fromXmlFile( Class<? extends Configamajig> T, File file ) throws ConfigException {
        String filename = file.getAbsolutePath();
        
        try {
            if( file.exists() && file.canRead() ) {
                JAXBContext jc = JAXBContext.<Class<? extends Configamajig>>newInstance( T );
                Unmarshaller u = jc.<T>createUnmarshaller();
                T config = ( T )u.<T>unmarshal( file );
                config.setSourceFilename( file.getAbsolutePath() );
                config.setSourceFile( file );
                config.validate();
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
     * An abstract method to facilitate implementation specific configuration validation
     * 
     * @throws ConfigException 
     */
    public abstract void validate() throws ConfigException;
    
    /**
     * An abstract reference to equals intended to encourage proper, atomic comparison of concrete Configamijig objects
     * 
     * @param o the "foreign" object to compare to the current object
     * @return a boolean value representing whether or not the specified object is equal to the current object
     */
    @Override
    public abstract boolean equals( Object o );
    
    /**
     * An abstract reference to hash intended to encourage proper, atomic comparison of concrete Configamijig objects
     * 
     * @return the calculated hashcode as an integer
     */
    @Override
    public abstract int hashCode();
}
