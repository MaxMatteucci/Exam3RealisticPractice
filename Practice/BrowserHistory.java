    package Practice;

    import java.util.Stack;

    public class BrowserHistory {
        private Stack<String> history;
        private Stack<String> forward;
        private int size=0;
        private int forwardSize=0;

        

        public BrowserHistory() {
            history = new Stack<>();
            forward=new Stack<>();
        }

        public void visitPage(String url) {
            history.push(url);
            size++;
        }

        public String goBack() {
            if (size>0) {
                size--;
                forward.push(history.peek());
                forwardSize++;

            return history.pop();}

            else {
                return "No history";
            }
            
        }

        public String goForward() {
            if (forwardSize>0) {
                String page=forward.pop();
                history.push(page);

            return page;}

            else {
                return "No history";
            }
            
        }

        public String currentPage() {
            if (size >0) {
            return history.peek(); }
            
            else {
                return "No current page.";
            }
        }

        public int historySize() {
            return history.size();
        }

        public int forwardSize() {
            return forward.size();
        }

        public static void main(String[] args) {
            BrowserHistory bh =new BrowserHistory();

            bh.visitPage("google.com");
            bh.visitPage("youtube.com");
            bh.visitPage("dog.com");
            bh.visitPage("cat.com");



            bh.goBack();
            System.out.println(bh.currentPage());
            bh.goForward();
            System.out.println(bh.currentPage());
            bh.goBack();
            System.out.println(bh.currentPage());



        


            
        }



        
    }
