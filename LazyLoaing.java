//lazy loading

class JudgeAnalytics{
    private static JudgeAnalytics instance;
    private JudgeAnalytics(){}
    public static JudgeAnalytics getInstance(){
        if(instance==null){
            instance=new JudgeAnalytics();
        }
        return instance;
    }
}
public class LazyLoaing {
    public static void main(String[] args) {
        JudgeAnalytics obj1 = JudgeAnalytics.getInstance();
        JudgeAnalytics obj2 = JudgeAnalytics.getInstance();
        System.out.println(obj1 == obj2);
    }
}
