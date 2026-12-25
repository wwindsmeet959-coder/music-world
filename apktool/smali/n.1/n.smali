.class public final Ln/n;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Ln/v;

.field public final synthetic g:Ln/w;


# direct methods
.method public synthetic constructor <init>(Ln/v;Ln/w;I)V
    .locals 0

    iput p3, p0, Ln/n;->e:I

    iput-object p1, p0, Ln/n;->f:Ln/v;

    iput-object p2, p0, Ln/n;->g:Ln/w;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iget v0, p0, Ln/n;->e:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Ln/l;

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    const/high16 v0, 0x3f800000    # 1.0f

    if-eqz p1, :cond_1

    const/4 v1, 0x1

    if-eq p1, v1, :cond_2

    const/4 v1, 0x2

    if-ne p1, v1, :cond_0

    iget-object p1, p0, Ln/n;->g:Ln/w;

    iget-object p1, p1, Ln/w;->a:Ln/E;

    iget-object p1, p1, Ln/E;->a:Ln/x;

    if-eqz p1, :cond_2

    iget v0, p1, Ln/x;->a:F

    goto :goto_0

    :cond_0
    new-instance p1, LB1/c;

    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    throw p1

    :cond_1
    iget-object p1, p0, Ln/n;->f:Ln/v;

    iget-object p1, p1, Ln/v;->a:Ln/E;

    iget-object p1, p1, Ln/E;->a:Ln/x;

    if-eqz p1, :cond_2

    iget v0, p1, Ln/x;->a:F

    :cond_2
    :goto_0
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    return-object p1

    :pswitch_0
    check-cast p1, Lo/c0;

    sget-object v0, Ln/l;->d:Ln/l;

    sget-object v1, Ln/l;->e:Ln/l;

    invoke-virtual {p1, v0, v1}, Lo/c0;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4

    iget-object p1, p0, Ln/n;->f:Ln/v;

    iget-object p1, p1, Ln/v;->a:Ln/E;

    iget-object p1, p1, Ln/E;->a:Ln/x;

    if-eqz p1, :cond_3

    iget-object p1, p1, Ln/x;->b:Lo/z;

    if-nez p1, :cond_7

    :cond_3
    sget-object p1, Ln/q;->a:Lo/S;

    goto :goto_1

    :cond_4
    sget-object v0, Ln/l;->f:Ln/l;

    invoke-virtual {p1, v1, v0}, Lo/c0;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_6

    iget-object p1, p0, Ln/n;->g:Ln/w;

    iget-object p1, p1, Ln/w;->a:Ln/E;

    iget-object p1, p1, Ln/E;->a:Ln/x;

    if-eqz p1, :cond_5

    iget-object p1, p1, Ln/x;->b:Lo/z;

    if-nez p1, :cond_7

    :cond_5
    sget-object p1, Ln/q;->a:Lo/S;

    goto :goto_1

    :cond_6
    sget-object p1, Ln/q;->a:Lo/S;

    :cond_7
    :goto_1
    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
