.class public final LF/p;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:Lb0/c;

.field public final b:F

.field public final c:Z

.field public d:Ljava/lang/Float;

.field public e:Lb0/c;

.field public final f:Lo/d;

.field public final g:Lo/d;

.field public final h:Lo/d;

.field public final i:LQ2/n;

.field public final j:LJ/j0;

.field public final k:LJ/j0;


# direct methods
.method public constructor <init>(Lb0/c;FZ)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LF/p;->a:Lb0/c;

    iput p2, p0, LF/p;->b:F

    iput-boolean p3, p0, LF/p;->c:Z

    const/4 p1, 0x0

    invoke-static {p1}, Lo/e;->a(F)Lo/d;

    move-result-object p2

    iput-object p2, p0, LF/p;->f:Lo/d;

    invoke-static {p1}, Lo/e;->a(F)Lo/d;

    move-result-object p2

    iput-object p2, p0, LF/p;->g:Lo/d;

    invoke-static {p1}, Lo/e;->a(F)Lo/d;

    move-result-object p1

    iput-object p1, p0, LF/p;->h:Lo/d;

    new-instance p1, LQ2/n;

    const/4 p2, 0x1

    invoke-direct {p1, p2}, LQ2/f0;-><init>(Z)V

    const/4 p2, 0x0

    invoke-virtual {p1, p2}, LQ2/f0;->N(LQ2/X;)V

    iput-object p1, p0, LF/p;->i:LQ2/n;

    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    sget-object p2, LJ/W;->i:LJ/W;

    invoke-static {p1, p2}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object p3

    iput-object p3, p0, LF/p;->j:LJ/j0;

    invoke-static {p1, p2}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object p1

    iput-object p1, p0, LF/p;->k:LJ/j0;

    return-void
.end method


# virtual methods
.method public final a(Lw2/c;)Ljava/lang/Object;
    .locals 8

    instance-of v0, p1, LF/i;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, LF/i;

    iget v1, v0, LF/i;->g:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LF/i;->g:I

    goto :goto_0

    :cond_0
    new-instance v0, LF/i;

    invoke-direct {v0, p0, p1}, LF/i;-><init>(LF/p;Lw2/c;)V

    :goto_0
    iget-object p1, v0, LF/i;->e:Ljava/lang/Object;

    sget-object v1, Lv2/a;->d:Lv2/a;

    iget v2, v0, LF/i;->g:I

    sget-object v3, Lq2/y;->a:Lq2/y;

    const/4 v4, 0x3

    const/4 v5, 0x2

    const/4 v6, 0x1

    const/4 v7, 0x0

    if-eqz v2, :cond_4

    if-eq v2, v6, :cond_3

    if-eq v2, v5, :cond_2

    if-ne v2, v4, :cond_1

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_5

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object v2, v0, LF/i;->d:LF/p;

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_3

    :cond_3
    iget-object v2, v0, LF/i;->d:LF/p;

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_2

    :cond_4
    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iput-object p0, v0, LF/i;->d:LF/p;

    iput v6, v0, LF/i;->g:I

    new-instance p1, LF/m;

    invoke-direct {p1, p0, v7}, LF/m;-><init>(LF/p;Lu2/d;)V

    invoke-static {p1, v0}, LQ2/y;->e(LD2/e;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_5

    goto :goto_1

    :cond_5
    move-object p1, v3

    :goto_1
    if-ne p1, v1, :cond_6

    return-object v1

    :cond_6
    move-object v2, p0

    :goto_2
    iget-object p1, v2, LF/p;->j:LJ/j0;

    sget-object v6, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {p1, v6}, LJ/j0;->setValue(Ljava/lang/Object;)V

    iput-object v2, v0, LF/i;->d:LF/p;

    iput v5, v0, LF/i;->g:I

    iget-object p1, v2, LF/p;->i:LQ2/n;

    invoke-virtual {p1, v0}, LQ2/f0;->q(Lw2/c;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_7

    return-object v1

    :cond_7
    :goto_3
    iput-object v7, v0, LF/i;->d:LF/p;

    iput v4, v0, LF/i;->g:I

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance p1, LF/o;

    invoke-direct {p1, v2, v7}, LF/o;-><init>(LF/p;Lu2/d;)V

    invoke-static {p1, v0}, LQ2/y;->e(LD2/e;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_8

    goto :goto_4

    :cond_8
    move-object p1, v3

    :goto_4
    if-ne p1, v1, :cond_9

    return-object v1

    :cond_9
    :goto_5
    return-object v3
.end method
