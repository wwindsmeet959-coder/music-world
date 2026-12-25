.class public final LY/c;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:LE2/s;


# direct methods
.method public constructor <init>(LA/G;LY/e;LE2/s;)V
    .locals 0

    const/4 p1, 0x0

    iput p1, p0, LY/c;->e:I

    .line 1
    iput-object p3, p0, LY/c;->f:LE2/s;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method

.method public synthetic constructor <init>(LE2/s;I)V
    .locals 0

    .line 2
    iput p2, p0, LY/c;->e:I

    iput-object p1, p0, LY/c;->f:LE2/s;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    iget v0, p0, LY/c;->e:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Lu0/p0;

    iget-object v0, p0, LY/c;->f:LE2/s;

    iget-boolean v1, v0, LE2/s;->d:Z

    const/4 v2, 0x1

    if-nez v1, :cond_1

    const-string v1, "null cannot be cast to non-null type androidx.compose.foundation.gestures.ScrollableContainerNode"

    invoke-static {v1, p1}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast p1, Lr/Y;

    iget-boolean p1, p1, Lr/Y;->q:Z

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    move p1, v2

    :goto_1
    iput-boolean p1, v0, LE2/s;->d:Z

    xor-int/2addr p1, v2

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1

    :pswitch_0
    check-cast p1, Lo0/m;

    iget-boolean p1, p1, Lo0/m;->s:Z

    if-eqz p1, :cond_2

    iget-object p1, p0, LY/c;->f:LE2/s;

    const/4 v0, 0x0

    iput-boolean v0, p1, LE2/s;->d:Z

    sget-object p1, Lu0/o0;->f:Lu0/o0;

    goto :goto_2

    :cond_2
    sget-object p1, Lu0/o0;->d:Lu0/o0;

    :goto_2
    return-object p1

    :pswitch_1
    check-cast p1, LY/e;

    iget-boolean p1, p1, LV/p;->p:Z

    if-nez p1, :cond_3

    sget-object p1, Lu0/o0;->e:Lu0/o0;

    goto :goto_3

    :cond_3
    iget-object p1, p0, LY/c;->f:LE2/s;

    iget-boolean v0, p1, LE2/s;->d:Z

    iput-boolean v0, p1, LE2/s;->d:Z

    sget-object p1, Lu0/o0;->d:Lu0/o0;

    :goto_3
    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
