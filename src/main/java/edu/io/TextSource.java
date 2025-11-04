package edu.io;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class TextSource implements Iterable<String>{
    private final String txt;
    public TextSource(String txt){
        this.txt=txt;
    }
    @Override
    public Iterator<String> iterator() {
        return new CharacterIterator(txt);
    }
    public Iterator<String> wordIterator(){
        return new WordIterator(txt);
    }

    private static class WordIterator implements Iterator<String>{

        private String txt;

        public WordIterator(String txt){
            this.txt = txt;
        }

        @Override
        public boolean hasNext() {
            if(!txt.isEmpty() && txt!=null) return true;
            return false;
        }

        @Override
        public String next() {
            if(!hasNext())throw new NoSuchElementException();
                int space = txt.indexOf(" ");
                String out;
                if(space == -1){
                    out = txt.substring(0, txt.length());
                    txt = "";
                } else {
                    out = txt.substring(0, space);
                    if(space < txt.length()) txt = txt.substring(space+1, txt.length());
                    else txt = "";
                }
                return out; 
        }
    }

    private static class CharacterIterator implements Iterator<String>{
        private String txt;

        public CharacterIterator(String txt){
            this.txt = txt;
        }
        @Override
        public boolean hasNext() {
            if(!txt.isEmpty() && txt!=null)return true;
            return false;
        }

        @Override
        public String next() {
            if(!hasNext()) throw new NoSuchElementException();
                String out = txt.substring(0, 1);
                txt = txt.substring(1, txt.length());
                return out;
            
        }
    }
}
