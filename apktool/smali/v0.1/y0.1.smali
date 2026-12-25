.class public abstract Lv0/y0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LJ/Y0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    sget-object v0, Lv0/L;->H:Lv0/L;

    new-instance v1, LJ/Y0;

    invoke-direct {v1, v0}, LJ/p0;-><init>(LD2/a;)V

    sput-object v1, Lv0/y0;->a:LJ/Y0;

    return-void
.end method

.method public static final a(LA/C;LA/g;Lw2/c;)V
    .locals 4

    instance-of v0, p2, Lv0/w0;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lv0/w0;

    iget v1, v0, Lv0/w0;->e:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lv0/w0;->e:I

    goto :goto_0

    :cond_0
    new-instance v0, Lv0/w0;

    invoke-direct {v0, p2}, Lw2/c;-><init>(Lu2/d;)V

    :goto_0
    iget-object p2, v0, Lv0/w0;->d:Ljava/lang/Object;

    iget v1, v0, Lv0/w0;->e:I

    const/4 v2, 0x1

    if-eqz v1, :cond_2

    if-eq v1, v2, :cond_1

    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_1
    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V

    new-instance p0, LB1/c;

    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    throw p0

    :cond_2
    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V

    move-object p2, p0

    check-cast p2, LV/p;

    iget-object p2, p2, LV/p;->d:LV/p;

    iget-boolean p2, p2, LV/p;->p:Z

    if-eqz p2, :cond_4

    invoke-static {p0}, Lu0/f;->w(Lu0/m;)Lu0/f0;

    move-result-object p2

    invoke-static {p0}, Lu0/f;->v(Lu0/m;)Lu0/D;

    move-result-object p0

    iget-object p0, p0, Lu0/D;->w:LJ/w;

    check-cast p0, LR/d;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v1, Lv0/y0;->a:LJ/Y0;

    invoke-static {p0, v1}, LJ/d;->P(LJ/n0;LJ/p0;)Ljava/lang/Object;

    move-result-object p0

    if-nez p0, :cond_3

    iput v2, v0, Lv0/w0;->e:I

    invoke-static {p2, p1, v0}, Lv0/y0;->b(Lu0/f0;LA/g;Lw2/c;)V

    return-void

    :cond_3
    new-instance p0, Ljava/lang/ClassCastException;

    invoke-direct {p0}, Ljava/lang/ClassCastException;-><init>()V

    throw p0

    :cond_4
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "establishTextInputSession called from an unattached node"

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static final b(Lu0/f0;LA/g;Lw2/c;)V
    .locals 4

    instance-of v0, p2, Lv0/x0;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lv0/x0;

    iget v1, v0, Lv0/x0;->e:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lv0/x0;->e:I

    goto :goto_0

    :cond_0
    new-instance v0, Lv0/x0;

    invoke-direct {v0, p2}, Lw2/c;-><init>(Lu2/d;)V

    :goto_0
    iget-object p2, v0, Lv0/x0;->d:Ljava/lang/Object;

    iget v1, v0, Lv0/x0;->e:I

    const/4 v2, 0x1

    if-eqz v1, :cond_3

    if-eq v1, v2, :cond_2

    const/4 p0, 0x2

    if-eq v1, p0, :cond_1

    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_1
    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V

    new-instance p0, LB1/c;

    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    throw p0

    :cond_2
    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V

    new-instance p0, LB1/c;

    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    throw p0

    :cond_3
    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V

    iput v2, v0, Lv0/x0;->e:I

    check-cast p0, Lv0/t;

    invoke-virtual {p0, p1, v0}, Lv0/t;->I(LA/g;Lw2/c;)V

    return-void
.end method
