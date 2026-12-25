.class public final Lo0/l;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:LE2/w;


# direct methods
.method public synthetic constructor <init>(LE2/w;I)V
    .locals 0

    iput p2, p0, Lo0/l;->e:I

    iput-object p1, p0, Lo0/l;->f:LE2/w;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    iget v0, p0, Lo0/l;->e:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Lu0/p0;

    const-string v0, "null cannot be cast to non-null type androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode"

    invoke-static {v0, p1}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast p1, Lv/U;

    iget-object p1, p1, Lv/U;->q:Lv/E;

    iget-object v0, p0, Lo0/l;->f:LE2/w;

    iget-object v1, v0, LE2/w;->d:Ljava/lang/Object;

    check-cast v1, Ljava/util/List;

    if-eqz v1, :cond_0

    invoke-interface {v1, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    filled-new-array {p1}, [Lv/E;

    move-result-object p1

    invoke-static {p1}, Lr2/m;->v([Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object v1

    :goto_0
    iput-object v1, v0, LE2/w;->d:Ljava/lang/Object;

    sget-object p1, Lu0/o0;->e:Lu0/o0;

    return-object p1

    :pswitch_0
    check-cast p1, Ls0/Q;

    iget-object v0, p0, Lo0/l;->f:LE2/w;

    iput-object p1, v0, LE2/w;->d:Ljava/lang/Object;

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_1
    check-cast p1, Ls0/Q;

    iget-object v0, p0, Lo0/l;->f:LE2/w;

    iput-object p1, v0, LE2/w;->d:Ljava/lang/Object;

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_2
    check-cast p1, Lo0/m;

    iget-boolean v0, p1, Lo0/m;->r:Z

    if-eqz v0, :cond_1

    iget-boolean v0, p1, Lo0/m;->s:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, Lo0/l;->f:LE2/w;

    iput-object p1, v0, LE2/w;->d:Ljava/lang/Object;

    :cond_1
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object p1

    :pswitch_3
    check-cast p1, Lo0/m;

    sget-object v0, Lu0/o0;->d:Lu0/o0;

    iget-boolean v1, p1, Lo0/m;->s:Z

    if-eqz v1, :cond_2

    iget-object v1, p0, Lo0/l;->f:LE2/w;

    iput-object p1, v1, LE2/w;->d:Ljava/lang/Object;

    iget-boolean p1, p1, Lo0/m;->r:Z

    if-eqz p1, :cond_2

    sget-object v0, Lu0/o0;->e:Lu0/o0;

    :cond_2
    return-object v0

    :pswitch_4
    check-cast p1, Lo0/m;

    iget-object v0, p0, Lo0/l;->f:LE2/w;

    iget-object v1, v0, LE2/w;->d:Ljava/lang/Object;

    if-nez v1, :cond_3

    iget-boolean v2, p1, Lo0/m;->s:Z

    if-eqz v2, :cond_3

    iput-object p1, v0, LE2/w;->d:Ljava/lang/Object;

    goto :goto_1

    :cond_3
    if-eqz v1, :cond_4

    iget-boolean v1, p1, Lo0/m;->r:Z

    if-eqz v1, :cond_4

    iget-boolean v1, p1, Lo0/m;->s:Z

    if-eqz v1, :cond_4

    iput-object p1, v0, LE2/w;->d:Ljava/lang/Object;

    :cond_4
    :goto_1
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
