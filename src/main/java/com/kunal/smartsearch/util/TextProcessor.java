package com.kunal.smartsearch.util;
import java.util.*; import java.util.stream.*;
public final class TextProcessor{
 private static final Set<String> STOP=Set.of("a","an","the","is","are","was","were","for","of","to","and","or","in","on","with","by","from","as","at","be","this","that");
 public static List<String> tokenize(String text){ if(text==null||text.isBlank()) return List.of(); return Arrays.stream(text.toLowerCase().replaceAll("[^a-z0-9 ]"," ").split("\\s+")).filter(t->t.length()>1).filter(t->!STOP.contains(t)).map(TextProcessor::stem).collect(Collectors.toList());}
 public static Map<String,Integer> frequencies(List<String> tokens){Map<String,Integer> m=new HashMap<>(); for(String t:tokens)m.put(t,m.getOrDefault(t,0)+1); return m;}
 public static String stem(String t){ if(t.endsWith("ing")&&t.length()>5)return t.substring(0,t.length()-3); if(t.endsWith("ed")&&t.length()>4)return t.substring(0,t.length()-2); if(t.endsWith("s")&&t.length()>3)return t.substring(0,t.length()-1); return t;}
 public static String snippet(String c,List<String> tokens){ if(c==null||c.isBlank())return ""; String l=c.toLowerCase(); for(String t:tokens){int i=l.indexOf(t.toLowerCase()); if(i>=0){int s=Math.max(0,i-60), e=Math.min(c.length(),i+160); return (s>0?"...":"")+c.substring(s,e)+(e<c.length()?"...":"");}} return c.length()<180?c:c.substring(0,180)+"...";}
}
