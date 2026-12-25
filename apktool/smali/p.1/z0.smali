.class public final Lp/z0;
.super LV/p;
.source "SourceFile"

# interfaces
.implements Lu0/m0;


# instance fields
.field public q:Lp/C0;

.field public r:Z

.field public s:Z


# virtual methods
.method public final B(LB0/i;)V
    .locals 5

    sget-object v0, LB0/s;->a:[LL2/e;

    sget-object v0, LB0/q;->l:LB0/t;

    sget-object v1, LB0/s;->a:[LL2/e;

    const/4 v2, 0x6

    aget-object v2, v1, v2

    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v0, p1, v2}, LB0/t;->a(LB0/i;Ljava/lang/Object;)V

    new-instance v0, LB0/g;

    new-instance v2, Lp/y0;

    const/4 v3, 0x0

    invoke-direct {v2, p0, v3}, Lp/y0;-><init>(Lp/z0;I)V

    new-instance v3, Lp/y0;

    const/4 v4, 0x1

    invoke-direct {v3, p0, v4}, Lp/y0;-><init>(Lp/z0;I)V

    iget-boolean v4, p0, Lp/z0;->r:Z

    invoke-direct {v0, v2, v3, v4}, LB0/g;-><init>(LD2/a;LD2/a;Z)V

    iget-boolean v2, p0, Lp/z0;->s:Z

    if-eqz v2, :cond_0

    sget-object v2, LB0/q;->p:LB0/t;

    const/16 v3, 0xb

    aget-object v1, v1, v3

    invoke-virtual {v2, p1, v0}, LB0/t;->a(LB0/i;Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    sget-object v2, LB0/q;->o:LB0/t;

    const/16 v3, 0xa

    aget-object v1, v1, v3

    invoke-virtual {v2, p1, v0}, LB0/t;->a(LB0/i;Ljava/lang/Object;)V

    :goto_0
    return-void
.end method
