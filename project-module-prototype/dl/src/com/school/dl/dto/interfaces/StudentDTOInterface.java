package com.school.dl.dto.interfaces;
import java.math.*;
public interface StudentDTOInterface extends java.io.Serializable
{
      public int getRollNumber();
      public void setRollNumber(int rollNumber);
     public String getName();
     public void setName(String name);
     public char getGender();
    public void setGender(char gender);
    public java.sql.Date getDateOfBirth();
  public void setDateOfBirth(java.sql.Date dateOfBirth);
  public BigDecimal getFamilyIncome();
  public void setFamilyIncome(BigDecimal familyIncome);
}