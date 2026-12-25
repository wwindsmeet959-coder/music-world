.class public final synthetic LV1/T3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/a;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:LV1/S2;

.field public final synthetic g:La0/h;

.field public final synthetic h:LJ/c0;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;LV1/S2;La0/h;LJ/c0;I)V
    .locals 0

    iput p5, p0, LV1/T3;->d:I

    iput-object p1, p0, LV1/T3;->e:Ljava/lang/String;

    iput-object p2, p0, LV1/T3;->f:LV1/S2;

    iput-object p3, p0, LV1/T3;->g:La0/h;

    iput-object p4, p0, LV1/T3;->h:LJ/c0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 4

    iget v0, p0, LV1/T3;->d:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LV1/T3;->f:LV1/S2;

    iget-object v1, p0, LV1/T3;->g:La0/h;

    iget-object v2, p0, LV1/T3;->h:LJ/c0;

    iget-object v3, p0, LV1/T3;->e:Ljava/lang/String;

    invoke-static {v0, v1, v2, v3}, LV1/V3;->c(LV1/S2;La0/h;LJ/c0;Ljava/lang/String;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_0
    iget-object v0, p0, LV1/T3;->f:LV1/S2;

    iget-object v1, p0, LV1/T3;->g:La0/h;

    iget-object v2, p0, LV1/T3;->h:LJ/c0;

    iget-object v3, p0, LV1/T3;->e:Ljava/lang/String;

    invoke-static {v0, v1, v2, v3}, LV1/V3;->c(LV1/S2;La0/h;LJ/c0;Ljava/lang/String;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_1
    iget-object v0, p0, LV1/T3;->f:LV1/S2;

    iget-object v1, p0, LV1/T3;->g:La0/h;

    iget-object v2, p0, LV1/T3;->h:LJ/c0;

    iget-object v3, p0, LV1/T3;->e:Ljava/lang/String;

    invoke-static {v0, v1, v2, v3}, LV1/V3;->c(LV1/S2;La0/h;LJ/c0;Ljava/lang/String;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
