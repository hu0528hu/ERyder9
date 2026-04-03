public class Feedback {
    private String firstname;
    private String lastname;
    private String email;
    private String completefeedback;
    private String reviewID;
    private boolean longFeedback;

    


    public Feedback(String firstname,String lastname,String email){
        this.firstname=firstname;
        this.lastname=lastname;
        this.email=email;
       
    }

    public void analyseFeedback(boolean isConcatenation,String sent1,String sent2,String sent3,String sent4,String sent5 ){
        if(isConcatenation){
            this.completefeedback=feedbackUsingConcatenation(sent1, sent2, sent3, sent4, sent5);
            checkFeedbackLength(completefeedback);
            createReviewID(firstname, lastname, completefeedback);
        }else{
            this.completefeedback=feedbackUsingStringBuilder(sent1, sent2, sent3, sent4, sent5);
            checkFeedbackLength(completefeedback);
            createReviewID(firstname, lastname, completefeedback);
        }
    }

    private String feedbackUsingConcatenation(String sent1,String sent2,String sent3,String sent4,String sent5){
        String concatenatedFeedback=sent1+sent2+sent3+sent4+sent5;
        return concatenatedFeedback;
    }

    private String feedbackUsingStringBuilder(String sent1,String sent2,String sent3,String sent4,String sent5){
        StringBuilder sb=new StringBuilder();
        sb.append(sent1+sent2+sent3+sent4+sent5);

        return sb.toString();
    }
 
    private boolean checkFeedbackLength(String completeFeedback){
        int length=completeFeedback.length();
        if(length>500){
            longFeedback=true;
        }else{
            longFeedback=false;
        }

        return longFeedback;

    }

    private void createReviewID(String firstName,String lastName,String completeFeedback){
        String reviewID=firstName+lastName;
        reviewID=reviewID.substring(2, 6).toUpperCase();
        reviewID=(reviewID+completeFeedback.substring(10, 15)).toLowerCase();
        int length=completeFeedback.length();
        reviewID=reviewID+length+"_";
        reviewID=reviewID+System.currentTimeMillis();
        reviewID=reviewID.replace(" ","");
        this.reviewID=reviewID;
        
    }

    public String toString(){
        return firstname +lastname +email+completefeedback +longFeedback +reviewID;
    }
}
