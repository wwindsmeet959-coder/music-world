.class public final Ln/t;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Ln/u;


# direct methods
.method public synthetic constructor <init>(Ln/u;I)V
    .locals 0

    iput p2, p0, Ln/t;->e:I

    iput-object p1, p0, Ln/t;->f:Ln/u;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    iget v0, p0, Ln/t;->e:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Lo/c0;

    sget-object v0, Ln/l;->d:Ln/l;

    sget-object v1, Ln/l;->e:Ln/l;

    invoke-virtual {p1, v0, v1}, Lo/c0;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    iget-object v2, p0, Ln/t;->f:Ln/u;

    if-eqz v0, :cond_1

    iget-object p1, v2, Ln/u;->u:Ln/v;

    iget-object p1, p1, Ln/v;->a:Ln/E;

    iget-object p1, p1, Ln/E;->b:Ln/C;

    if-eqz p1, :cond_0

    iget-object p1, p1, Ln/C;->b:Lo/m0;

    goto :goto_0

    :cond_0
    sget-object p1, Ln/q;->b:Lo/S;

    goto :goto_0

    :cond_1
    sget-object v0, Ln/l;->f:Ln/l;

    invoke-virtual {p1, v1, v0}, Lo/c0;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_3

    iget-object p1, v2, Ln/u;->v:Ln/w;

    iget-object p1, p1, Ln/w;->a:Ln/E;

    iget-object p1, p1, Ln/E;->b:Ln/C;

    if-eqz p1, :cond_2

    iget-object p1, p1, Ln/C;->b:Lo/m0;

    goto :goto_0

    :cond_2
    sget-object p1, Ln/q;->b:Lo/S;

    goto :goto_0

    :cond_3
    sget-object p1, Ln/q;->b:Lo/S;

    :goto_0
    return-object p1

    :pswitch_0
    check-cast p1, Lo/c0;

    sget-object v0, Ln/l;->d:Ln/l;

    sget-object v1, Ln/l;->e:Ln/l;

    invoke-virtual {p1, v0, v1}, Lo/c0;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    const/4 v2, 0x0

    iget-object v3, p0, Ln/t;->f:Ln/u;

    if-eqz v0, :cond_4

    iget-object p1, v3, Ln/u;->u:Ln/v;

    goto :goto_1

    :cond_4
    sget-object v0, Ln/l;->f:Ln/l;

    invoke-virtual {p1, v1, v0}, Lo/c0;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_5

    iget-object p1, v3, Ln/u;->v:Ln/w;

    goto :goto_1

    :cond_5
    sget-object v2, Ln/q;->c:Lo/S;

    :goto_1
    if-nez v2, :cond_6

    sget-object v2, Ln/q;->c:Lo/S;

    :cond_6
    return-object v2

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
