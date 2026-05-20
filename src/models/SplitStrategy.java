package models;

public enum SplitStrategy {
    EXACT {
        @Override
        public Split computeSplit(Expense expense){
            return null;
        }
    }, EQUAL {
        @Override
        public Split computeSplit(Expense expense){
            return null;
        }
    }, PERCENTAGE {
        @Override
        public Split computeSplit(Expense expense){
            return null;
        }
    };

    public abstract Split computeSplit(Expense expense);
}
