package com.umm.strudat.tree;

import com.umm.strudat.structures.CustomArrayList;

public class SearchResult<T> {
    private final boolean found;
    private final T data;
    private final int steps;
    private final CustomArrayList<String> path;

    public SearchResult(boolean found, T data, int steps, CustomArrayList<String> path) {
        this.found = found;
        this.data = data;
        this.steps = steps;
        this.path = path;
    }

    public boolean isFound() { return found; }
    public T getData() { return data; }
    public int getSteps() { return steps; }
    public CustomArrayList<String> getPath() { return path; }

    @Override
    public String toString() {
        return String.format("SearchResult{found=%s, steps=%d, path=%s}", found, steps, path);
    }
}
