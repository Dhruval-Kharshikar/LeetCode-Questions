// Java Iterator interface reference:
// https://docs.oracle.com/javase/8/docs/api/java/util/Iterator.html

class PeekingIterator implements Iterator<Integer> {

    Iterator<Integer> iter;
    Integer next;
	public PeekingIterator(Iterator<Integer> iter) {
	    // initialize any member here.
        this.iter = iter;
        if(iter.hasNext()){
            next = iter.next();
        }
        else{
            next = null;
        }
	}
	
        int n = 0;
    // Returns the next element in the iteration without advancing the iterator.
	public Integer peek() {
        return next;
	}
	
	// hasNext() and next() should behave the same as in the Iterator interface.
	// Override them if needed.
	@Override
	public Integer next() {
        Integer curr = next;
        if(iter.hasNext()){
            next = iter.next();
        }
        else{
            next = null;
        }
        return curr;
	}
	
	@Override
	public boolean hasNext() {
	    return next!=null;
	}
}