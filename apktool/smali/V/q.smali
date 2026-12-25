.class public interface abstract LV/q;
.super Ljava/lang/Object;
.source "SourceFile"


# virtual methods
.method public abstract a(Ljava/lang/Object;LD2/e;)Ljava/lang/Object;
.end method

.method public abstract b(LD2/c;)Z
.end method

.method public c(LV/q;)LV/q;
    .locals 1

    sget-object v0, LV/n;->a:LV/n;

    if-ne p1, v0, :cond_0

    move-object v0, p0

    goto :goto_0

    :cond_0
    new-instance v0, LV/k;

    invoke-direct {v0, p0, p1}, LV/k;-><init>(LV/q;LV/q;)V

    :goto_0
    return-object v0
.end method
