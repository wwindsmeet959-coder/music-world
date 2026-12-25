.class public final LB0/p;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/e;


# static fields
.field public static final f:LB0/p;

.field public static final g:LB0/p;

.field public static final h:LB0/p;

.field public static final i:LB0/p;

.field public static final j:LB0/p;

.field public static final k:LB0/p;

.field public static final l:LB0/p;

.field public static final m:LB0/p;

.field public static final n:LB0/p;

.field public static final o:LB0/p;

.field public static final p:LB0/p;


# instance fields
.field public final synthetic e:I


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 3

    new-instance v0, LB0/p;

    const/4 v1, 0x2

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LB0/p;-><init>(II)V

    sput-object v0, LB0/p;->f:LB0/p;

    new-instance v0, LB0/p;

    const/4 v1, 0x2

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, LB0/p;-><init>(II)V

    sput-object v0, LB0/p;->g:LB0/p;

    new-instance v0, LB0/p;

    const/4 v1, 0x2

    const/4 v2, 0x2

    invoke-direct {v0, v1, v2}, LB0/p;-><init>(II)V

    sput-object v0, LB0/p;->h:LB0/p;

    new-instance v0, LB0/p;

    const/4 v1, 0x2

    const/4 v2, 0x3

    invoke-direct {v0, v1, v2}, LB0/p;-><init>(II)V

    sput-object v0, LB0/p;->i:LB0/p;

    new-instance v0, LB0/p;

    const/4 v1, 0x2

    const/4 v2, 0x4

    invoke-direct {v0, v1, v2}, LB0/p;-><init>(II)V

    sput-object v0, LB0/p;->j:LB0/p;

    new-instance v0, LB0/p;

    const/4 v1, 0x2

    const/4 v2, 0x5

    invoke-direct {v0, v1, v2}, LB0/p;-><init>(II)V

    sput-object v0, LB0/p;->k:LB0/p;

    new-instance v0, LB0/p;

    const/4 v1, 0x2

    const/4 v2, 0x6

    invoke-direct {v0, v1, v2}, LB0/p;-><init>(II)V

    sput-object v0, LB0/p;->l:LB0/p;

    new-instance v0, LB0/p;

    const/4 v1, 0x2

    const/4 v2, 0x7

    invoke-direct {v0, v1, v2}, LB0/p;-><init>(II)V

    sput-object v0, LB0/p;->m:LB0/p;

    new-instance v0, LB0/p;

    const/4 v1, 0x2

    const/16 v2, 0x8

    invoke-direct {v0, v1, v2}, LB0/p;-><init>(II)V

    sput-object v0, LB0/p;->n:LB0/p;

    new-instance v0, LB0/p;

    const/4 v1, 0x2

    const/16 v2, 0x9

    invoke-direct {v0, v1, v2}, LB0/p;-><init>(II)V

    sput-object v0, LB0/p;->o:LB0/p;

    new-instance v0, LB0/p;

    const/4 v1, 0x2

    const/16 v2, 0xa

    invoke-direct {v0, v1, v2}, LB0/p;-><init>(II)V

    sput-object v0, LB0/p;->p:LB0/p;

    return-void
.end method

.method public synthetic constructor <init>(II)V
    .locals 0

    iput p2, p0, LB0/p;->e:I

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iget v0, p0, LB0/p;->e:I

    packed-switch v0, :pswitch_data_0

    if-nez p1, :cond_0

    move-object p1, p2

    :cond_0
    return-object p1

    :pswitch_0
    check-cast p1, LB0/a;

    check-cast p2, LB0/a;

    new-instance v0, LB0/a;

    if-eqz p1, :cond_1

    iget-object v1, p1, LB0/a;->a:Ljava/lang/String;

    if-nez v1, :cond_2

    :cond_1
    iget-object v1, p2, LB0/a;->a:Ljava/lang/String;

    :cond_2
    if-eqz p1, :cond_3

    iget-object p1, p1, LB0/a;->b:Lq2/e;

    if-nez p1, :cond_4

    :cond_3
    iget-object p1, p2, LB0/a;->b:Lq2/e;

    :cond_4
    invoke-direct {v0, v1, p1}, LB0/a;-><init>(Ljava/lang/String;Lq2/e;)V

    return-object v0

    :pswitch_1
    check-cast p1, Ljava/lang/Boolean;

    check-cast p2, Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    return-object p1

    :pswitch_2
    check-cast p1, Ljava/lang/Float;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->floatValue()F

    return-object p1

    :pswitch_3
    check-cast p1, Ljava/util/List;

    check-cast p2, Ljava/util/List;

    if-eqz p1, :cond_5

    invoke-static {p1}, Lr2/l;->Z(Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object p1

    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    move-object p2, p1

    :cond_5
    return-object p2

    :pswitch_4
    check-cast p1, Ljava/lang/String;

    check-cast p2, Ljava/lang/String;

    return-object p1

    :pswitch_5
    check-cast p1, LB0/f;

    check-cast p2, LB0/f;

    iget p2, p2, LB0/f;->a:I

    return-object p1

    :pswitch_6
    check-cast p1, Ljava/lang/String;

    check-cast p2, Ljava/lang/String;

    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "merge function called on unmergeable property PaneTitle."

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :pswitch_7
    check-cast p1, Lq2/y;

    check-cast p2, Lq2/y;

    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "merge function called on unmergeable property IsPopup. A popup should not be a child of a clickable/focusable node."

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :pswitch_8
    check-cast p1, Lq2/y;

    check-cast p2, Lq2/y;

    return-object p1

    :pswitch_9
    check-cast p1, Ljava/util/List;

    check-cast p2, Ljava/util/List;

    if-eqz p1, :cond_6

    invoke-static {p1}, Lr2/l;->Z(Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object p1

    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    move-object p2, p1

    :cond_6
    return-object p2

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
