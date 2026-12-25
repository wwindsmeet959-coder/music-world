.class public final LV/m;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/c;


# static fields
.field public static final e:LV/m;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LV/m;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, LE2/m;-><init>(I)V

    sput-object v0, LV/m;->e:LV/m;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LV/o;

    instance-of p1, p1, LV/l;

    xor-int/lit8 p1, p1, 0x1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1
.end method
