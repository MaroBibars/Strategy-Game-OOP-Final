/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MidtermOOP;

/**
 *
 * @author marwanbibars
 */
public class Report {
    private String Title;
    private String Data;
    
    
    public Report(){
        Title = "Report";
        Data = "";
    }
    
    public Report(String title, String data){
        Title = title;
        Data = data;
    }
    
    //getters
    public String getTitle(){
        return Title;
    }
    
    public String getData(){
        return Data;
    }
    
    //setters
    public void setTitle(String title){
        Title = title;
    }
    
    public void setData(String data){
        Data = data;
    }
    
    
    public int Rank(IRank item){
        int score = item.CalcScore();
        Data = "Score = " + score;
        return score;
    }
    
    public String toString(){
        return "Reports: " + Title + "\n"+ Data;
    }
    
    public boolean equals(Object o){
        Report r = (Report) o;
        return Title.equals(r.Title)&& Data.equals(r.Data);
    }
}
