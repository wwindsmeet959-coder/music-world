.class public final Lv0/J0;
.super LV/p;
.source "SourceFile"

# interfaces
.implements Lu0/m0;


# instance fields
.field public q:Ljava/lang/String;


# virtual methods
.method public final B(LB0/i;)V
    .locals 4

    iget-object v0, p0, Lv0/J0;->q:Ljava/lang/String;

    sget-object v1, LB0/s;->a:[LL2/e;

    sget-object v1, LB0/q;->s:LB0/t;

    sget-object v2, LB0/s;->a:[LL2/e;

    const/16 v3, 0xd

    aget-object v2, v2, v3

    invoke-virtual {v1, p1, v0}, LB0/t;->a(LB0/i;Ljava/lang/Object;)V

    return-void
.end method
