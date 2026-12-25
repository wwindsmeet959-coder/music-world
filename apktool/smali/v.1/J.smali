.class public final Lv/J;
.super LV/p;
.source "SourceFile"

# interfaces
.implements Lu0/m0;


# instance fields
.field public q:LL2/c;

.field public r:Lu/d;

.field public s:Lr/T;

.field public t:Z

.field public u:Z

.field public v:LB0/g;

.field public final w:Lv/H;

.field public x:Lv/H;


# direct methods
.method public constructor <init>(LL2/c;Lu/d;Lr/T;ZZ)V
    .locals 0

    invoke-direct {p0}, LV/p;-><init>()V

    iput-object p1, p0, Lv/J;->q:LL2/c;

    iput-object p2, p0, Lv/J;->r:Lu/d;

    iput-object p3, p0, Lv/J;->s:Lr/T;

    iput-boolean p4, p0, Lv/J;->t:Z

    iput-boolean p5, p0, Lv/J;->u:Z

    new-instance p1, Lv/H;

    const/4 p2, 0x0

    invoke-direct {p1, p0, p2}, Lv/H;-><init>(Lv/J;I)V

    iput-object p1, p0, Lv/J;->w:Lv/H;

    invoke-virtual {p0}, Lv/J;->I0()V

    return-void
.end method


# virtual methods
.method public final B(LB0/i;)V
    .locals 7

    sget-object v0, LB0/s;->a:[LL2/e;

    sget-object v0, LB0/q;->l:LB0/t;

    sget-object v1, LB0/s;->a:[LL2/e;

    const/4 v2, 0x6

    aget-object v2, v1, v2

    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v0, p1, v2}, LB0/t;->a(LB0/i;Ljava/lang/Object;)V

    iget-object v0, p0, Lv/J;->w:Lv/H;

    sget-object v2, LB0/q;->D:LB0/t;

    invoke-virtual {p1, v2, v0}, LB0/i;->g(LB0/t;Ljava/lang/Object;)V

    iget-object v0, p0, Lv/J;->s:Lr/T;

    sget-object v2, Lr/T;->d:Lr/T;

    const/4 v3, 0x0

    const-string v4, "scrollAxisRange"

    if-ne v0, v2, :cond_1

    iget-object v0, p0, Lv/J;->v:LB0/g;

    if-eqz v0, :cond_0

    sget-object v2, LB0/q;->p:LB0/t;

    const/16 v4, 0xb

    aget-object v4, v1, v4

    invoke-virtual {v2, p1, v0}, LB0/t;->a(LB0/i;Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    invoke-static {v4}, LE2/l;->i(Ljava/lang/String;)V

    throw v3

    :cond_1
    iget-object v0, p0, Lv/J;->v:LB0/g;

    if-eqz v0, :cond_4

    sget-object v2, LB0/q;->o:LB0/t;

    const/16 v4, 0xa

    aget-object v4, v1, v4

    invoke-virtual {v2, p1, v0}, LB0/t;->a(LB0/i;Ljava/lang/Object;)V

    :goto_0
    iget-object v0, p0, Lv/J;->x:Lv/H;

    if-eqz v0, :cond_2

    sget-object v2, LB0/h;->f:LB0/t;

    new-instance v4, LB0/a;

    invoke-direct {v4, v3, v0}, LB0/a;-><init>(Ljava/lang/String;Lq2/e;)V

    invoke-virtual {p1, v2, v4}, LB0/i;->g(LB0/t;Ljava/lang/Object;)V

    :cond_2
    new-instance v0, Lv/G;

    const/4 v2, 0x0

    invoke-direct {v0, p0, v2}, Lv/G;-><init>(Lv/J;I)V

    sget-object v2, LB0/h;->A:LB0/t;

    new-instance v4, LB0/a;

    new-instance v5, LA/J;

    const/4 v6, 0x3

    invoke-direct {v5, v6, v0}, LA/J;-><init>(ILjava/lang/Object;)V

    invoke-direct {v4, v3, v5}, LB0/a;-><init>(Ljava/lang/String;Lq2/e;)V

    invoke-virtual {p1, v2, v4}, LB0/i;->g(LB0/t;Ljava/lang/Object;)V

    iget-object v0, p0, Lv/J;->r:Lu/d;

    iget-boolean v0, v0, Lu/d;->b:Z

    const/4 v2, 0x1

    const/4 v3, -0x1

    if-eqz v0, :cond_3

    new-instance v0, LB0/b;

    invoke-direct {v0, v3, v2}, LB0/b;-><init>(II)V

    goto :goto_1

    :cond_3
    new-instance v0, LB0/b;

    invoke-direct {v0, v2, v3}, LB0/b;-><init>(II)V

    :goto_1
    sget-object v2, LB0/q;->f:LB0/t;

    const/16 v3, 0x14

    aget-object v1, v1, v3

    invoke-virtual {v2, p1, v0}, LB0/t;->a(LB0/i;Ljava/lang/Object;)V

    return-void

    :cond_4
    invoke-static {v4}, LE2/l;->i(Ljava/lang/String;)V

    throw v3
.end method

.method public final I0()V
    .locals 4

    new-instance v0, LB0/g;

    new-instance v1, Lv/G;

    const/4 v2, 0x1

    invoke-direct {v1, p0, v2}, Lv/G;-><init>(Lv/J;I)V

    new-instance v2, Lv/G;

    const/4 v3, 0x2

    invoke-direct {v2, p0, v3}, Lv/G;-><init>(Lv/J;I)V

    iget-boolean v3, p0, Lv/J;->u:Z

    invoke-direct {v0, v1, v2, v3}, LB0/g;-><init>(LD2/a;LD2/a;Z)V

    iput-object v0, p0, Lv/J;->v:LB0/g;

    iget-boolean v0, p0, Lv/J;->t:Z

    if-eqz v0, :cond_0

    new-instance v0, Lv/H;

    const/4 v1, 0x1

    invoke-direct {v0, p0, v1}, Lv/H;-><init>(Lv/J;I)V

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    iput-object v0, p0, Lv/J;->x:Lv/H;

    return-void
.end method

.method public final x0()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method
