.class public final LY/d;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/c;


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, LY/e;

    iget-object v0, p1, LV/p;->d:LV/p;

    iget-boolean v0, v0, LV/p;->p:Z

    if-nez v0, :cond_0

    sget-object p1, Lu0/o0;->e:Lu0/o0;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    iput-object v0, p1, LY/e;->q:LY/e;

    sget-object p1, Lu0/o0;->d:Lu0/o0;

    :goto_0
    return-object p1
.end method
