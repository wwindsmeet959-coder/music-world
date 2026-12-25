.class public abstract Lv0/x;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final a(Le1/d;LB0/n;)V
    .locals 3

    invoke-static {p1}, Lv0/K;->f(LB0/n;)Z

    move-result v0

    if-eqz v0, :cond_1

    sget-object v0, LB0/h;->g:LB0/t;

    iget-object p1, p1, LB0/n;->d:LB0/i;

    iget-object p1, p1, LB0/i;->d:Ljava/util/LinkedHashMap;

    invoke-virtual {p1, v0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    const/4 v0, 0x0

    if-nez p1, :cond_0

    move-object p1, v0

    :cond_0
    check-cast p1, LB0/a;

    if-eqz p1, :cond_1

    new-instance v1, Le1/b;

    const v2, 0x102003d

    iget-object p1, p1, LB0/a;->a:Ljava/lang/String;

    invoke-direct {v1, v0, v2, p1, v0}, Le1/b;-><init>(Ljava/lang/Object;ILjava/lang/String;Ljava/lang/Class;)V

    invoke-virtual {p0, v1}, Le1/d;->a(Le1/b;)V

    :cond_1
    return-void
.end method
