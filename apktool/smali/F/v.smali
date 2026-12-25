.class public final LF/v;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/a;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:LJ/c0;


# direct methods
.method public synthetic constructor <init>(LJ/c0;I)V
    .locals 0

    iput p2, p0, LF/v;->e:I

    iput-object p1, p0, LF/v;->f:LJ/c0;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 2

    iget v0, p0, LF/v;->e:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LF/v;->f:LJ/c0;

    invoke-interface {v0}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    return-object v0

    :pswitch_0
    iget-object v0, p0, LF/v;->f:LJ/c0;

    if-eqz v0, :cond_0

    invoke-interface {v0}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return-object v0

    :pswitch_1
    iget-object v0, p0, LF/v;->f:LJ/c0;

    invoke-interface {v0}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LD2/a;

    invoke-interface {v0}, LD2/a;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lu/i;

    return-object v0

    :pswitch_2
    new-instance v0, Lu/g;

    iget-object v1, p0, LF/v;->f:LJ/c0;

    invoke-interface {v1}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LD2/c;

    invoke-direct {v0, v1}, Lu/g;-><init>(LD2/c;)V

    return-object v0

    :pswitch_3
    iget-object v0, p0, LF/v;->f:LJ/c0;

    invoke-interface {v0}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LF/h;

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
