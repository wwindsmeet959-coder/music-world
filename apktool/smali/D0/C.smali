.class public final LD0/C;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/a;


# static fields
.field public static final e:LD0/C;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LD0/C;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LE2/m;-><init>(I)V

    sput-object v0, LD0/C;->e:LD0/C;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 1

    sget-object v0, LD0/D;->d:LO0/l;

    return-object v0
.end method
