/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.robotaccomplice.configamajig;

import java.io.File;

/**
 *
 * @author vermi
 */
public interface Configamajig {

    
    public String getSourceFilename();
    
    public void setSourceFilename( String filename );
    
    public File getSourceFile();
    
    public void setSourceFile( File f );
    
    public File toXmlFile( String fileName ) throws ConfigException;

    public abstract <T extends ConfigamajigBase> T fromXmlFile( Class T );
    
    public abstract <T extends ConfigamajigBase> T fromXmlFile( Class T, String fileName );
    
    public abstract <T extends ConfigamajigBase> T fromXmlFile( Class T, File file ) 
            throws ConfigException;
            
    @Override
    public boolean equals( Object o );
    
    @Override
    public int hashCode();
}
