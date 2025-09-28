//Eager Loading 
class JudgeAnalytics{
    private final static JudgeAnalytics instance = new JudgeAnalytics();
    private JudgeAnalytics(){

    }
    public static JudgeAnalytics getInstance(){
        return instance;
    }
}
class Singleton{
    public static void main(String[] args)
{
    JudgeAnalytics obj1=JudgeAnalytics.getInstance();
    JudgeAnalytics obj2=JudgeAnalytics.getInstance();
         System.out.println(obj1==obj2);
}
}