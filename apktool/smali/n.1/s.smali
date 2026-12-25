.class public final Ln/s;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Ln/u;

.field public final synthetic g:J


# direct methods
.method public synthetic constructor <init>(Ln/u;JI)V
    .locals 0

    iput p4, p0, Ln/s;->e:I

    iput-object p1, p0, Ln/s;->f:Ln/u;

    iput-wide p2, p0, Ln/s;->g:J

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    iget v0, p0, Ln/s;->e:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Ln/l;

    iget-object v0, p0, Ln/s;->f:Ln/u;

    iget-object v1, v0, Ln/u;->u:Ln/v;

    iget-object v1, v1, Ln/v;->a:Ln/E;

    iget-object v1, v1, Ln/E;->b:Ln/C;

    iget-wide v2, p0, Ln/s;->g:J

    const-wide/16 v4, 0x0

    if-eqz v1, :cond_0

    iget-object v1, v1, Ln/C;->a:LE2/m;

    new-instance v6, LP0/j;

    invoke-direct {v6, v2, v3}, LP0/j;-><init>(J)V

    invoke-interface {v1, v6}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LP0/h;

    iget-wide v6, v1, LP0/h;->a:J

    goto :goto_0

    :cond_0
    move-wide v6, v4

    :goto_0
    iget-object v0, v0, Ln/u;->v:Ln/w;

    iget-object v0, v0, Ln/w;->a:Ln/E;

    iget-object v0, v0, Ln/E;->b:Ln/C;

    if-eqz v0, :cond_1

    iget-object v0, v0, Ln/C;->a:LE2/m;

    new-instance v1, LP0/j;

    invoke-direct {v1, v2, v3}, LP0/j;-><init>(J)V

    invoke-interface {v0, v1}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LP0/h;

    iget-wide v0, v0, LP0/h;->a:J

    goto :goto_1

    :cond_1
    move-wide v0, v4

    :goto_1
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    if-eqz p1, :cond_3

    const/4 v2, 0x1

    if-eq p1, v2, :cond_4

    const/4 v2, 0x2

    if-ne p1, v2, :cond_2

    move-wide v4, v0

    goto :goto_2

    :cond_2
    new-instance p1, LB1/c;

    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    throw p1

    :cond_3
    move-wide v4, v6

    :cond_4
    :goto_2
    new-instance p1, LP0/h;

    invoke-direct {p1, v4, v5}, LP0/h;-><init>(J)V

    return-object p1

    :pswitch_0
    check-cast p1, Ln/l;

    iget-object v0, p0, Ln/s;->f:Ln/u;

    iget-object v1, v0, Ln/u;->z:LV/d;

    const-wide/16 v2, 0x0

    if-nez v1, :cond_5

    goto :goto_3

    :cond_5
    invoke-virtual {v0}, Ln/u;->I0()LV/d;

    move-result-object v1

    if-nez v1, :cond_6

    goto :goto_3

    :cond_6
    iget-object v1, v0, Ln/u;->z:LV/d;

    invoke-virtual {v0}, Ln/u;->I0()LV/d;

    move-result-object v0

    invoke-static {v1, v0}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_7

    goto :goto_3

    :cond_7
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    if-eqz p1, :cond_9

    const/4 v0, 0x1

    if-eq p1, v0, :cond_9

    const/4 v0, 0x2

    if-ne p1, v0, :cond_8

    goto :goto_3

    :cond_8
    new-instance p1, LB1/c;

    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    throw p1

    :cond_9
    :goto_3
    new-instance p1, LP0/h;

    invoke-direct {p1, v2, v3}, LP0/h;-><init>(J)V

    return-object p1

    :pswitch_1
    check-cast p1, Ln/l;

    iget-object v0, p0, Ln/s;->f:Ln/u;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    iget-wide v0, p0, Ln/s;->g:J

    if-eqz p1, :cond_b

    const/4 v2, 0x1

    if-eq p1, v2, :cond_b

    const/4 v2, 0x2

    if-ne p1, v2, :cond_a

    goto :goto_4

    :cond_a
    new-instance p1, LB1/c;

    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    throw p1

    :cond_b
    :goto_4
    new-instance p1, LP0/j;

    invoke-direct {p1, v0, v1}, LP0/j;-><init>(J)V

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
