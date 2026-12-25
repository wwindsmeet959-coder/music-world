.class public abstract LU2/i;
.super LU2/g;
.source "SourceFile"


# instance fields
.field public final g:LT2/f;


# direct methods
.method public constructor <init>(ILS2/a;LT2/f;Lu2/i;)V
    .locals 0

    invoke-direct {p0, p4, p1, p2}, LU2/g;-><init>(Lu2/i;ILS2/a;)V

    iput-object p3, p0, LU2/i;->g:LT2/f;

    return-void
.end method


# virtual methods
.method public final a(LS2/r;LU2/f;)Ljava/lang/Object;
    .locals 1

    new-instance v0, LU2/x;

    invoke-direct {v0, p1}, LU2/x;-><init>(LS2/r;)V

    invoke-virtual {p0, v0, p2}, LU2/i;->d(LT2/g;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, Lv2/a;->d:Lv2/a;

    if-ne p1, p2, :cond_0

    goto :goto_0

    :cond_0
    sget-object p1, Lq2/y;->a:Lq2/y;

    :goto_0
    return-object p1
.end method

.method public final collect(LT2/g;Lu2/d;)Ljava/lang/Object;
    .locals 6

    sget-object v0, Lq2/y;->a:Lq2/y;

    iget v1, p0, LU2/g;->e:I

    const/4 v2, -0x3

    sget-object v3, Lv2/a;->d:Lv2/a;

    if-ne v1, v2, :cond_4

    invoke-interface {p2}, Lu2/d;->getContext()Lu2/i;

    move-result-object v1

    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    new-instance v4, LQ2/q;

    const/4 v5, 0x0

    invoke-direct {v4, v5}, LQ2/q;-><init>(I)V

    iget-object v5, p0, LU2/g;->d:Lu2/i;

    invoke-interface {v5, v2, v4}, Lu2/i;->A(Ljava/lang/Object;LD2/e;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-nez v2, :cond_0

    invoke-interface {v1, v5}, Lu2/i;->z(Lu2/i;)Lu2/i;

    move-result-object v2

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    invoke-static {v1, v5, v2}, LQ2/y;->h(Lu2/i;Lu2/i;Z)Lu2/i;

    move-result-object v2

    :goto_0
    invoke-static {v2, v1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_1

    invoke-virtual {p0, p1, p2}, LU2/i;->d(LT2/g;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v3, :cond_5

    :goto_1
    move-object v0, p1

    goto :goto_3

    :cond_1
    sget-object v4, Lu2/e;->d:Lu2/e;

    invoke-interface {v2, v4}, Lu2/i;->f(Lu2/h;)Lu2/g;

    move-result-object v5

    invoke-interface {v1, v4}, Lu2/i;->f(Lu2/h;)Lu2/g;

    move-result-object v1

    invoke-static {v5, v1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4

    invoke-interface {p2}, Lu2/d;->getContext()Lu2/i;

    move-result-object v1

    instance-of v4, p1, LU2/x;

    if-nez v4, :cond_3

    instance-of v4, p1, LU2/s;

    if-eqz v4, :cond_2

    goto :goto_2

    :cond_2
    new-instance v4, LT2/d;

    invoke-direct {v4, p1, v1}, LT2/d;-><init>(LT2/g;Lu2/i;)V

    move-object p1, v4

    :cond_3
    :goto_2
    new-instance v1, LU2/h;

    const/4 v4, 0x0

    invoke-direct {v1, p0, v4}, LU2/h;-><init>(LU2/i;Lu2/d;)V

    invoke-static {v2}, LV2/a;->m(Lu2/i;)Ljava/lang/Object;

    move-result-object v4

    invoke-static {v2, p1, v4, v1, p2}, LU2/c;->a(Lu2/i;Ljava/lang/Object;Ljava/lang/Object;LD2/e;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v3, :cond_5

    goto :goto_1

    :cond_4
    invoke-super {p0, p1, p2}, LU2/g;->collect(LT2/g;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v3, :cond_5

    goto :goto_1

    :cond_5
    :goto_3
    return-object v0
.end method

.method public abstract d(LT2/g;Lu2/d;)Ljava/lang/Object;
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v1, p0, LU2/i;->g:LT2/f;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, " -> "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-super {p0}, LU2/g;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
