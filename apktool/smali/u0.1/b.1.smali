.class public final Lu0/b;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/a;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Lu0/c;


# direct methods
.method public synthetic constructor <init>(Lu0/c;I)V
    .locals 0

    iput p2, p0, Lu0/b;->e:I

    iput-object p1, p0, Lu0/b;->f:Lu0/c;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 3

    iget v0, p0, Lu0/b;->e:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lu0/b;->f:Lu0/c;

    iget-object v1, v0, Lu0/c;->q:LV/o;

    const-string v2, "null cannot be cast to non-null type androidx.compose.ui.modifier.ModifierLocalConsumer"

    invoke-static {v2, v1}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast v1, Lt/T;

    invoke-virtual {v1, v0}, Lt/T;->f(Lt0/f;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_0
    iget-object v0, p0, Lu0/b;->f:Lu0/c;

    invoke-virtual {v0}, Lu0/c;->K0()V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
