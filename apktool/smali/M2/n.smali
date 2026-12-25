.class public final LM2/n;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Iterable;
.implements LF2/a;


# instance fields
.field public final synthetic d:I

.field public final e:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    iput p1, p0, LM2/n;->d:I

    iput-object p2, p0, LM2/n;->e:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final iterator()Ljava/util/Iterator;
    .locals 2

    iget v0, p0, LM2/n;->d:I

    packed-switch v0, :pswitch_data_0

    new-instance v0, LM2/b;

    iget-object v1, p0, LM2/n;->e:Ljava/lang/Object;

    check-cast v1, Lp/K;

    iget-object v1, v1, Lp/K;->f:Ljava/lang/Object;

    check-cast v1, [Ljava/lang/Object;

    invoke-static {v1}, LE2/l;->g([Ljava/lang/Object;)LE2/b;

    move-result-object v1

    invoke-direct {v0, v1}, LM2/b;-><init>(Ljava/util/Iterator;)V

    return-object v0

    :pswitch_0
    iget-object v0, p0, LM2/n;->e:Ljava/lang/Object;

    check-cast v0, LN2/c;

    new-instance v1, LN2/b;

    invoke-direct {v1, v0}, LN2/b;-><init>(LN2/c;)V

    return-object v1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
