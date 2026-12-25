.class public final Lt/H;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:LL/d;


# direct methods
.method public synthetic constructor <init>(ILL/d;)V
    .locals 0

    iput p1, p0, Lt/H;->e:I

    iput-object p2, p0, Lt/H;->f:LL/d;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    iget v0, p0, Lt/H;->e:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, LV/o;

    iget-object v0, p0, Lt/H;->f:LL/d;

    invoke-virtual {v0, p1}, LL/d;->c(Ljava/lang/Object;)V

    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object p1

    :pswitch_0
    check-cast p1, Ls0/P;

    iget-object p1, p0, Lt/H;->f:LL/d;

    iget v0, p1, LL/d;->f:I

    if-lez v0, :cond_1

    iget-object p1, p1, LL/d;->d:[Ljava/lang/Object;

    const/4 v1, 0x0

    :cond_0
    aget-object v2, p1, v1

    check-cast v2, Ls0/I;

    invoke-interface {v2}, Ls0/I;->m()V

    add-int/lit8 v1, v1, 0x1

    if-lt v1, v0, :cond_0

    :cond_1
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
