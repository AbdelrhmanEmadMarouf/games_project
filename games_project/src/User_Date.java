import java.lang.invoke.StringConcatFactory;

import javax.swing.ImageIcon;

public class User_Date {
 
    private String ID;
    private String name;
    private String email;
    private String phone;
    private String country;
    private String gender;
    private String day;
    private String month;
    private String year;
    private String personalphoto;
    private String Password ;
    private String Score ;
    private String Friends_ID;
    private String Friends_Request;
   
     User_Date (String ID    , String name    , String email ,
                String phone , String country , String gender,
                String day   , String month   , String year  ,
                String personalphoto , String Score ,String Password ,
                String Friends_ID , String Friends_Request ){
                
                this.ID = ID;
                this.name = name ;
                this.email = email ; 
                this.phone = phone ;
                this.country = country ;
                this.gender = gender ;
                this.day  = day ;
                this.month = month ;
                this.year = year ;
                this.personalphoto = personalphoto  ;    
                this.Score=Score;
                this.Password=Password;
                this.Friends_ID=Friends_ID;
                this.Friends_Request=Friends_Request;

     }
 
 

    //! setter
    public void setName(String name) {
        this.name = name;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public void setPhone(String phone) {
        this.phone = phone;
    }
    public void setCountry(String country) {
        this.country = country;
    }
    public void setGender(String gender) {
        this.gender = gender;
    }
    public void setDay(String day) {
        this.day = day;
    }
    public void setMonth(String month) {
        this.month = month;
    }
    public void setYear(String year) {
        this.year = year;
    }
    public void setPersonalphoto(String personalphoto) {
        this.personalphoto = personalphoto;
    }
    public void setID(String ID){
         this.ID=ID;
    }
    public void setScore(String Score){
         this.Score=Score;
    }
    public void setPassword(String Password){
        this.Password=Password;
    }
    public void setFriends_ID(String friends_ID) {
        Friends_ID = friends_ID;
    }
    public void setFriends_Request(String friends_Request) {
         Friends_Request = friends_Request;
     }
  
    //!getter
    public String getName() {
        return this.name;
    }
    public String getEmail() {
        return this.email;
    }
    public String getPhone() {
        return this.phone;
    }
    public String getCountry() {
        return this.country;
    }
    public String getGender() {
        return this.gender;
    }
    public String getDay() {
        return this.day;
    }
    public String getMonth() {
        return this.month;
    }
    public String getYear() {
        return this.year;
    }
    public String getPersonalphoto() {
        return this.personalphoto;
    }
    public String getID() {
        return this.ID;
    }
    public String getScore() {
        return this.Score;
    }
    public String getPassword(){
       return this.Password;
    }
    public String getFriends_ID() {
        return Friends_ID;
    }
    public String getFriends_Request() {
         return Friends_Request;
     }

}
