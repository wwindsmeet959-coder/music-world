.class public final LJ/U0;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Ll/D;


# direct methods
.method public synthetic constructor <init>(Ll/D;I)V
    .locals 0

    iput p2, p0, LJ/U0;->e:I

    iput-object p1, p0, LJ/U0;->f:Ll/D;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iget v0, p0, LJ/U0;->e:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LJ/U0;->f:Ll/D;

    if-ne p1, v0, :cond_0

    const-string p1, "(this)"

    goto :goto_0

    :cond_0
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    :goto_0
    return-object p1

    :pswitch_0
    instance-of v0, p1, LT/z;

    if-eqz v0, :cond_1

    move-object v0, p1

    check-cast v0, LT/z;

    const/4 v1, 0x4

    invoke-virtual {v0, v1}, LT/z;->e(I)V

    :cond_1
    iget-object v0, p0, LJ/U0;->f:Ll/D;

    invoke-virtual {v0, p1}, Ll/D;->a(Ljava/lang/Object;)Z

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
